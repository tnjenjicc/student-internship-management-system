package org.unibl.etf.ip.internship.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.WorkDiaryRequest;
import org.unibl.etf.ip.internship.dto.WorkDiaryResponse;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.model.WorkDiary;
import org.unibl.etf.ip.internship.repository.InternshipRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;
import org.unibl.etf.ip.internship.repository.WorkDiaryRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkDiaryService {
	
	private final WorkDiaryRepository wdRepository;
	private final StudentRepository sRepository;
	private final InternshipRepository iRepository;
	
	
	public List<WorkDiaryResponse> getByStudentAndInternship(int studentId, int internshipId) {
		return wdRepository.findByStudentIdAndInternshipIdOrderByWeek(studentId, internshipId)
							.stream().map(this::toResponse).collect(Collectors.toList());
	}
	
	public List<WorkDiaryResponse> getByStudent(int studentId) {
		return wdRepository.findByStudentId(studentId)
				.stream().map(this::toResponse).collect(Collectors.toList());
	}

	public List<WorkDiaryResponse> getByInternship(int internshipId) {
		return wdRepository.findByInternshipId(internshipId)
				.stream().map(this::toResponse).collect(Collectors.toList());
	}
	
	
	@Transactional
	public WorkDiaryResponse save(int studentId, WorkDiaryRequest req) {
		Student student = sRepository.findById(studentId)
									.orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
		Internship internship = iRepository.findById(req.getInternshipId())
									.orElseThrow(() -> new RuntimeException("Internship not found: " + req.getInternshipId()));
		
		WorkDiary wd = wdRepository.findByStudentIdAndInternshipIdOrderByWeek(studentId, req.getInternshipId())
									.stream()
									.filter(d -> d.getWeek() == (req.getWeek()))
									.findFirst()
									.orElseGet(() -> {
										WorkDiary d = new WorkDiary();
										d.setStudent(student);
										d.setInternship(internship);
										return d;
									});
		wd.setWeek(req.getWeek());
		wd.setDateFrom(req.getDateFrom());
		wd.setDateTo(req.getDateTo());
		wd.setActivities(req.getActivities());
		wd.setUpdatedAt(LocalDateTime.now());
		
		return toResponse(wdRepository.save(wd));
									
	}
	
	
	
	private WorkDiaryResponse toResponse(WorkDiary d) {
        WorkDiaryResponse r = new WorkDiaryResponse();
        r.setId(d.getId());
        r.setStudentId(d.getStudent().getId());
        r.setInternshipId(d.getInternship().getId());
        r.setInternshipName(d.getInternship().getName());
        r.setWeek(d.getWeek());
        r.setDateFrom(d.getDateFrom());
        r.setDateTo(d.getDateTo());
        r.setActivities(d.getActivities());
        r.setUpdatedAt(d.getUpdatedAt());
        return r;
    }
	

}
