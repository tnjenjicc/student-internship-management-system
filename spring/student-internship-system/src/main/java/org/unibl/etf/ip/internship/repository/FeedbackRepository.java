package org.unibl.etf.ip.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.Feedback;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
	Optional<Feedback> findByStudentIdAndInternshipId(int studentId, int internshipId);
	List<Feedback> findByStudentId(int studentId);
	List<Feedback> findByCompanyId(int companyId);
}
