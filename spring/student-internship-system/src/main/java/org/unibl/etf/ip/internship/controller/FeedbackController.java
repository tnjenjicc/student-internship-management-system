package org.unibl.etf.ip.internship.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.FeedbackRequest;
import org.unibl.etf.ip.internship.dto.FeedbackResponse;
import org.unibl.etf.ip.internship.service.FeedbackService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
class FeedbackController {

    private final FeedbackService feedbackService;

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<FeedbackResponse>> getByStudent(@PathVariable int studentId) {
        return ResponseEntity.ok(feedbackService.getByStudent(studentId));
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<FeedbackResponse>> getByCompany(@PathVariable int companyId) {
        return ResponseEntity.ok(feedbackService.getByCompany(companyId));
    }

    @PostMapping("/company/{companyId}")
    public ResponseEntity<FeedbackResponse> saveFeedback(@PathVariable int companyId, @Valid @RequestBody FeedbackRequest req) {
        return ResponseEntity.ok(feedbackService.saveFeedback(companyId, req));
    }

    @PostMapping("/student/{studentId}/internship/{internshipId}/grade")
    public ResponseEntity<FeedbackResponse> saveFacultyGrade(@PathVariable int studentId, @PathVariable int internshipId, @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(feedbackService.saveFacultyGrade(studentId, internshipId, body.get("grade")));
    }
}
