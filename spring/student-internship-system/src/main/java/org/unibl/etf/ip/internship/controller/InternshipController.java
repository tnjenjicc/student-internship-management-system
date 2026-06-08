package org.unibl.etf.ip.internship.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.InternshipRequest;
import org.unibl.etf.ip.internship.dto.InternshipResponse;
import org.unibl.etf.ip.internship.service.InternshipService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/internships")
@RequiredArgsConstructor
public class InternshipController {

	private final InternshipService internshipService;
	
	@GetMapping
	public ResponseEntity<List<InternshipResponse>> getAll(@RequestParam(required = false) String search, @RequestParam(required = false) String company, @RequestParam(required = false) String technology, @RequestParam(required = false, defaultValue = "true") boolean activeOnly) {
		if(search != null && !search.isBlank())
			return ResponseEntity.ok(internshipService.search(search));
		if(company != null && !company.isBlank())
			return ResponseEntity.ok(internshipService.filterByCompany(company));
		if(technology != null && !technology.isBlank())
			return ResponseEntity.ok(internshipService.filterByTechnology(technology));
		if(activeOnly)
			return ResponseEntity.ok(internshipService.getActive());
		
		return ResponseEntity.ok(internshipService.getAll());

	}
	
	@GetMapping("/{id}")
	public ResponseEntity<InternshipResponse> getById(@PathVariable int id) {
		return ResponseEntity.ok(internshipService.getById(id));
	}
	
	@GetMapping("/company/{companyId}")
	public ResponseEntity<List<InternshipResponse>> getByCompany(@PathVariable int companyId) {
		return ResponseEntity.ok(internshipService.getByCompany(companyId));
	}
	
	
	@PostMapping("/company/{companyId}")
	public ResponseEntity<InternshipResponse> create(@PathVariable int companyId, @Valid @RequestBody InternshipRequest req) {
		return ResponseEntity.status(HttpStatus.CREATED).body(internshipService.create(companyId, req));
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<InternshipResponse> update(@PathVariable int id, @Valid @RequestBody InternshipRequest req) {
		return ResponseEntity.ok(internshipService.update(id, req));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable int id) {
		internshipService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	
	@PutMapping("/{internshipId}/toggle-active")
	public ResponseEntity<InternshipResponse> toggleActive(@PathVariable int internshipId) {
	    return ResponseEntity.ok(internshipService.toggleActive(internshipId));
	}

}
