package org.unibl.etf.ip.internship.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.CVRequest;
import org.unibl.etf.ip.internship.dto.CVResponse;
import org.unibl.etf.ip.internship.model.CV;
import org.unibl.etf.ip.internship.service.CVService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cv")
@RequiredArgsConstructor
public class CVController {

	private final CVService cvService;
	
	@GetMapping("/student/{studentId}")
	public ResponseEntity<CVResponse> getCV(@PathVariable int studentId) {
		CV cv = cvService.getByStudentId(studentId);
		return ResponseEntity.ok(cvService.toResponse(cv));
	}
	
	@PostMapping("/student/{studentId}")
	public ResponseEntity<CVResponse> saveCV(@PathVariable int studentId, @RequestBody CVRequest req) {
		CV cv = cvService.saveCv(studentId, req);
		return ResponseEntity.ok(cvService.toResponse(cv));
	}
	

}
