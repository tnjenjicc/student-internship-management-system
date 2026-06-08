package org.unibl.etf.ip.internship.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.AIRecommendationResponse;
import org.unibl.etf.ip.internship.service.AIRecommendationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/airecommendations")
@RequiredArgsConstructor
public class AIRecommendationController {

	private final AIRecommendationService aiService;
	

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AIRecommendationResponse>> getCached(@PathVariable int studentId) {
        return ResponseEntity.ok(aiService.getCachedRecommendations(studentId));
    }

    @PostMapping("/student/{studentId}/generate")
    public ResponseEntity<List<AIRecommendationResponse>> generate(@PathVariable int studentId) throws Exception {
        return ResponseEntity.ok(aiService.getRecommendations(studentId));
    }
	
}
