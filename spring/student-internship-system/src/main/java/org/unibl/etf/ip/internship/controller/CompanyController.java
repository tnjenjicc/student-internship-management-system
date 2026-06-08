package org.unibl.etf.ip.internship.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.CompanyRequest;
import org.unibl.etf.ip.internship.dto.CompanyResponse;
import org.unibl.etf.ip.internship.dto.InternshipResponse;
import org.unibl.etf.ip.internship.dto.MessageResponse;
import org.unibl.etf.ip.internship.service.CompanyService;
import org.unibl.etf.ip.internship.service.InternshipService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

	private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAll(@RequestParam(required = false) String search, @RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        if (search != null && !search.isBlank()) {
            return ResponseEntity.ok(companyService.search(search));
        }
        if (activeOnly) 
        	return ResponseEntity.ok(companyService.getActive());
        return ResponseEntity.ok(companyService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getById(@PathVariable int id) {
        return ResponseEntity.ok(companyService.getById(id));
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<CompanyResponse> getByUserId(@PathVariable int userId) {
        return ResponseEntity.ok(companyService.getByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<CompanyResponse> create(@Valid @RequestBody CompanyRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> update(@PathVariable int id, @Valid @RequestBody CompanyRequest req) {
        return ResponseEntity.ok(companyService.update(id, req));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        companyService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    
    
    
    @PutMapping("/{id}/activate")
    public ResponseEntity<MessageResponse> activate(@PathVariable int id) {
        companyService.setActive(id, true);
        return ResponseEntity.ok(new MessageResponse("Nalog aktiviran"));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<MessageResponse> deactivate(@PathVariable int id) {
        companyService.setActive(id, false);
        return ResponseEntity.ok(new MessageResponse("Nalog deaktiviran"));
    }
}
