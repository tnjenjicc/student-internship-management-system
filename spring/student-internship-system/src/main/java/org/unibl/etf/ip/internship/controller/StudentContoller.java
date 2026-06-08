package org.unibl.etf.ip.internship.controller;

import java.util.List;
import java.util.Map;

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
import org.springframework.web.multipart.MultipartFile;
import org.unibl.etf.ip.internship.dto.CompanyResponse;
import org.unibl.etf.ip.internship.dto.StudentRequest;
import org.unibl.etf.ip.internship.dto.StudentResponse;
import org.unibl.etf.ip.internship.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentContoller {

	private final StudentService studentService;
	
    
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAll(@RequestParam(required = false) String search) {
        if (search != null && !search.isBlank()) {
            return ResponseEntity.ok(studentService.search(search));
        }
        
        return ResponseEntity.ok(studentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable int id) {
        return ResponseEntity.ok(studentService.getById(id));
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<StudentResponse> getByUserId(@PathVariable int userId) {
        return ResponseEntity.ok(studentService.getByUserId(userId));
    }
    
    
    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> update(@PathVariable int id, @Valid @RequestBody StudentRequest req) {
        return ResponseEntity.ok(studentService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/photo")
    public ResponseEntity<Map<String, String>> uploadPhoto(@PathVariable int id, @RequestParam("file") MultipartFile file) throws Exception {
        String path = studentService.uploadPhoto(id, file);
        return ResponseEntity.ok(Map.of("path", path));
    }
    
    
    @PostMapping("/import-csv")
    public ResponseEntity<Map<String, Integer>> importCSV(@RequestParam("file") MultipartFile file) throws Exception {
    	int count = studentService.importFromCSV(file);
    	return ResponseEntity.ok(Map.of("imported", count));
    }

}
