package org.unibl.etf.ip.internship.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.WorkDiaryRequest;
import org.unibl.etf.ip.internship.dto.WorkDiaryResponse;
import org.unibl.etf.ip.internship.service.WorkDiaryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/diary")
@RequiredArgsConstructor
public class WorkDiaryController {

	private final WorkDiaryService wdService;
	
	@GetMapping("/student/{studentId}")
	public ResponseEntity<List<WorkDiaryResponse>> getByStudent(@PathVariable int studentId) {
		return ResponseEntity.ok(wdService.getByStudent(studentId));
	}
	
	@GetMapping("/internship/{internshipId}")
	public ResponseEntity<List<WorkDiaryResponse>> getByInternship(@PathVariable int internshipId) {
		return ResponseEntity.ok(wdService.getByInternship(internshipId));
	}
	
	@GetMapping("/student/{studentId}/internship/{internshipId}")
	public ResponseEntity<List<WorkDiaryResponse>> getByStudentAndInternship(@PathVariable int studentId, @PathVariable int internshipId) {
		return ResponseEntity.ok(wdService.getByStudentAndInternship(studentId, internshipId));
	}
	
	@PostMapping("/student/{studentId}")
	public ResponseEntity<WorkDiaryResponse> save(@PathVariable int studentId, @Valid @RequestBody WorkDiaryRequest req) {
		return ResponseEntity.ok(wdService.save(studentId, req));
	}
	
	
}
