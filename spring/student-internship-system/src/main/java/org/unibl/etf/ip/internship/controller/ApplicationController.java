package org.unibl.etf.ip.internship.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.ApplicationResponse;
import org.unibl.etf.ip.internship.model.Application;
import org.unibl.etf.ip.internship.repository.ApplicationRepository;
import org.unibl.etf.ip.internship.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
	
	private final ApplicationService applService;
	
	@GetMapping("/student/{studentId}")
	public ResponseEntity<List<ApplicationResponse>> getByStudent(@PathVariable int studentId) { 
		return ResponseEntity.ok(applService.getByStudent(studentId));
	}
	
	@GetMapping("/internship/{internshipId}")
	public ResponseEntity<List<ApplicationResponse>> getByInternship(@PathVariable int internshipId) { 
		return ResponseEntity.ok(applService.getByInternship(internshipId));
	}
	
	
	@PostMapping("/student/{studentId}/internship/{internshipId}")
	public ResponseEntity<ApplicationResponse> apply(@PathVariable int studentId, @PathVariable int internshipId) { 
		return ResponseEntity.status(HttpStatus.CREATED).body(applService.apply(studentId, internshipId));
	}
	
    @PutMapping("/{applicationId}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(@PathVariable int applicationId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(applService.updateStatus(applicationId, body.get("status")));
    }
}
