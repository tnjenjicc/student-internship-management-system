package org.unibl.etf.ip.internship.service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.ApplicationResponse;
import org.unibl.etf.ip.internship.dto.InternshipResponse;
import org.unibl.etf.ip.internship.model.Application;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.repository.ApplicationRepository;
import org.unibl.etf.ip.internship.repository.InternshipRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {
	private final ApplicationRepository applicationRepository;
	private final StudentRepository studentRepository;
	private final InternshipRepository internshipRepository;
	
	
	public List<ApplicationResponse> getByStudent(int studentId) {
		return applicationRepository.findByStudentId(studentId).stream()
																.map(this::toResponse).collect(Collectors.toList());
	}
	
	public List<ApplicationResponse> getByInternship(int internshipId) {
		return applicationRepository.findByInternshipId(internshipId).stream()
																.map(this::toResponse).collect(Collectors.toList());
	}
	
	
	
	@Transactional
	public ApplicationResponse apply(int studentId, int internshipId) {
		if(applicationRepository.existsByStudentIdAndInternshipId(studentId, internshipId)) {
			throw new RuntimeException("Student je vec prijavljen na ovu praksu");
			
		}
		
		Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student nije pronadjen"));
		
		Internship internship = internshipRepository.findById(internshipId).orElseThrow(() -> new RuntimeException("Praksa nije pronadjena"));
		
		Application app = new Application();
		app.setStudent(student);
		app.setInternship(internship);
		app.setStatus("PENDING");
		
		
		return toResponse(applicationRepository.save(app));
		
	}
	
	
    @Transactional
    public ApplicationResponse updateStatus(int applicationId, String status) {
        Application app = applicationRepository.findById(applicationId)
                								.orElseThrow(() -> new RuntimeException("Prijava nije pronadjena"));
        app.setStatus(status);
        app.setUpdatedAt(LocalDateTime.now());
        return toResponse(applicationRepository.save(app));
    }
	
	
	
	public ApplicationResponse toResponse(Application a) {
		ApplicationResponse r = new ApplicationResponse();
        r.setId(a.getId());
        r.setStudentId(a.getStudent().getId());
        r.setStudentName(a.getStudent().getFirtName() + " " + a.getStudent().getLastName());
        r.setInternshipId(a.getInternship().getId());
        r.setInternshipName(a.getInternship().getName());
        r.setStatus(a.getStatus());
        r.setAppliedAt(a.getAppliedAt());
       
        return r;
		
	}

}
