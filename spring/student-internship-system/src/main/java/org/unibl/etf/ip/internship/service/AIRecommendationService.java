package org.unibl.etf.ip.internship.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.AIRecommendationResponse;
import org.unibl.etf.ip.internship.model.AiRecommendation;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.repository.AIRecommendationRepository;
import org.unibl.etf.ip.internship.repository.InternshipRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@Service
@RequiredArgsConstructor
public class AIRecommendationService {

    private final CVService cvService;
    private final InternshipRepository internshipRepository;
    private final StudentRepository studentRepository;
    private final AIRecommendationRepository aiRecommendationRepository;

    @Value("${app.groq.api-key}")
    private String apiKey;

    @Value("${app.groq.api-url}")
    private String apiUrl;

    @Value("${app.groq.model}")
    private String model;

    @Value("${app.groq.max-recommendations}")
    private int maxRecommendations;

    private final OkHttpClient httpClient = new OkHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();



    @Transactional
    public List<AIRecommendationResponse> getRecommendations(int studentId) throws Exception {

        String cvText = cvService.buildCVText(studentId);

        List<Internship> internships = internshipRepository.findByActive(true);
        if (internships.isEmpty())
            return Collections.emptyList();

        String prompt = buildPrompt(cvText, internships);
        String aiResponse = callGroqAPI(prompt);
        List<AIScoreResult> scores = parseAIResponse(aiResponse);

        aiRecommendationRepository.deleteByStudentId(studentId);
        saveRecommendations(studentId, scores, internships);

        return scores.stream()
                .sorted(Comparator.comparingDouble(AIScoreResult::getScore).reversed())
                .limit(maxRecommendations)
                .<AIRecommendationResponse>map(score -> {
                    Internship internship = internships.stream()
                            .filter(i -> i.getId() == score.getId())
                            .findFirst().orElse(null);
                    if (internship == null) return null;
                    return buildRecommendationResponse(internship, score);
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }


    private String buildPrompt(String cvText, List<Internship> internships) {
        StringBuilder sb = new StringBuilder();

        sb.append("CV:\n");
        sb.append(cvText).append("\n\n");

        sb.append("PRAKSE:\n");
        for (Internship i : internships) {
            sb.append(i.getId()).append("|");
            sb.append(i.getTehnology()).append("|");
            sb.append(i.getDescription() != null
                    ? i.getDescription().substring(0, Math.min(120, i.getDescription().length()))
                    : "");
            sb.append("\n");
        }

        sb.append("\nFORMAT:\n");
        sb.append("[{\"id\":1,\"score\":0.8,\"reason\":\"...\"}]\n");
        sb.append("Pravila:\n");
        sb.append("- score 0-1\n");
        sb.append("- vrati JSON samo, bez ikakvog dodatnog teksta\n");
        sb.append("- ocijeni sve prakse\n");
        sb.append("- reason max 10 rijeci\n");

        return sb.toString();
    }


    private String callGroqAPI(String prompt) throws Exception {
        String requestBody = objectMapper.writeValueAsString(Map.of(
                "model", model,
                "messages", List.of(
                        Map.of(
                                "role", "user",
                                "content", prompt
                        )
                ),
                "temperature", 0.3
        ));

        Request request = new Request.Builder()
                .url(apiUrl)
                .post(RequestBody.create(requestBody, MediaType.parse("application/json")))
                .addHeader("Authorization", "Bearer " + apiKey)
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                String errorBody = response.body() != null ? response.body().string() : "no body";
                throw new RuntimeException("Groq API error " + response.code() + ": " + errorBody);
            }

            String body = response.body().string();
            JsonNode root = objectMapper.readTree(body);


            JsonNode choices = root.path("choices");
            if (choices.isEmpty()) {
                throw new RuntimeException("Groq nije vratio choices u odgovoru");
            }

            return choices.get(0)
                    .path("message")
                    .path("content")
                    .asText();
        }
    }



    private List<AIScoreResult> parseAIResponse(String response) {
        try {
            String cleaned = response.trim()
                    .replaceAll("(?s)```json", "")
                    .replaceAll("(?s)```", "")
                    .trim();

            List<AIScoreResult> results = new ArrayList<>();
            JsonNode array = objectMapper.readTree(cleaned);

            if (!array.isArray()) {
                throw new RuntimeException("AI nije vratio JSON niz");
            }

            for (JsonNode node : array) {
                AIScoreResult result = new AIScoreResult();
                result.setId(node.get("id").asInt());
                result.setScore(node.get("score").asDouble());
                result.setReason(node.get("reason").asText());
                results.add(result);
            }
            return results;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response: " + e.getMessage());
        }
    }


    void saveRecommendations(int studentId, List<AIScoreResult> scores, List<Internship> internships) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));

        for (AIScoreResult score : scores) {
            internships.stream()
                    .filter(i -> i.getId() == score.getId())
                    .findFirst()
                    .ifPresent(internship -> {
                        AiRecommendation rec = new AiRecommendation();
                        rec.setStudent(student);
                        rec.setInternship(internship);
                        rec.setScore(BigDecimal.valueOf(score.getScore()));
                        rec.setReasoning(score.getReason());
                        aiRecommendationRepository.save(rec);
                    });
        }
    }



    public List<AIRecommendationResponse> getCachedRecommendations(int studentId) {
        return aiRecommendationRepository
                .findByStudentIdOrderByScoreDesc(studentId).stream()
                .limit(maxRecommendations)
                .map(rec -> {
                    AIRecommendationResponse r = new AIRecommendationResponse();
                    r.setInternshipId(rec.getInternship().getId());
                    r.setInternshipName(rec.getInternship().getName());
                    r.setCompanyName(rec.getInternship().getCompany().getName());
                    r.setTechnologies(rec.getInternship().getTehnology());
                    r.setScore(rec.getScore());
                    r.setReasoning(rec.getReasoning());
                    r.setPeriodFrom(rec.getInternship().getPeriodFrom());
                    r.setPeriodTo(rec.getInternship().getPeriodTo());
                    return r;
                })
                .collect(Collectors.toList());
    }



    private AIRecommendationResponse buildRecommendationResponse(Internship i, AIScoreResult score) {
        AIRecommendationResponse r = new AIRecommendationResponse();
        r.setInternshipId(i.getId());
        r.setInternshipName(i.getName());
        r.setCompanyName(i.getCompany().getName());
        r.setTechnologies(i.getTehnology());
        r.setScore(BigDecimal.valueOf(score.getScore()));
        r.setReasoning(score.getReason());
        r.setPeriodFrom(i.getPeriodFrom());
        r.setPeriodTo(i.getPeriodTo());
        return r;
    }


    private static class AIScoreResult {
        private int id;
        private double score;
        private String reason;

        public int getId() {
        	return id; 
        }
        
        public void setId(int id) { 
        	this.id = id; 
        }
        public double getScore() { 
        	return score; 
        }
        public void setScore(double score) { 
        	this.score = score; 
        }
        public String getReason() { 
        	return reason; 
        }
        public void setReason(String reason) { 
        	this.reason = reason; 
        }
    }
}