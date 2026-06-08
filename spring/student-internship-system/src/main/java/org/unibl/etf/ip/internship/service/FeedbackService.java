package org.unibl.etf.ip.internship.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.FeedbackRequest;
import org.unibl.etf.ip.internship.dto.FeedbackResponse;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Feedback;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.repository.CompanyRepository;
import org.unibl.etf.ip.internship.repository.FeedbackRepository;
import org.unibl.etf.ip.internship.repository.InternshipRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final CompanyRepository companyRepository;
    private final StudentRepository studentRepository;
    private final InternshipRepository internshipRepository;

    public List<FeedbackResponse> getByStudent(int studentId) {
        return feedbackRepository.findByStudentId(studentId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    public List<FeedbackResponse> getByCompany(int companyId) {
        return feedbackRepository.findByCompanyId(companyId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public FeedbackResponse saveFeedback(int companyId, FeedbackRequest req) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("KOmpanija nije pronadjena"));
        Student student = studentRepository.findById(req.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student nije pronadjen"));
        Internship internship = internshipRepository.findById(req.getInternshipId())
                .orElseThrow(() -> new RuntimeException("Praksa nije pronadjena"));

        Feedback fb = feedbackRepository
                .findByStudentIdAndInternshipId(req.getStudentId(), req.getInternshipId())
                .orElseGet(() -> {
                    Feedback f = new Feedback();
                    f.setCompany(company);
                    f.setStudent(student);
                    f.setInternship(internship);
                    return f;
                });

        fb.setComment(req.getComment());
        fb.setGradeCompany(req.getGradeCompany());
        fb.setUpdatedAt(LocalDateTime.now());
        return toResponse(feedbackRepository.save(fb));
    }

    @Transactional
    public FeedbackResponse saveFacultyGrade(int studentId, int internshipId, int grade) {
        Feedback fb = feedbackRepository.findByStudentIdAndInternshipId(studentId, internshipId)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        fb.setGradeFaculty(grade);
        fb.setUpdatedAt(LocalDateTime.now());
        return toResponse(feedbackRepository.save(fb));
    }

    private FeedbackResponse toResponse(Feedback f) {
        FeedbackResponse r = new FeedbackResponse();
        r.setId(f.getId());
        r.setStudentId(f.getStudent().getId());
        r.setStudentName(f.getStudent().getFullName());
        r.setInternshipId(f.getInternship().getId());
        r.setInternshipName(f.getInternship().getName());
        r.setComment(f.getComment());
        r.setGradeCompany(f.getGradeCompany());
        r.setGradeFaculty(f.getGradeFaculty());
        r.setUpdatedAt(f.getUpdatedAt());
        return r;
    }
}

