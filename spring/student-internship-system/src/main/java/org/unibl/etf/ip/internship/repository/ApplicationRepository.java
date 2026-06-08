package org.unibl.etf.ip.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Integer> {
	List<Application> findByStudentId(int studentId);
	List<Application> findByInternshipId(int internshipId);
	Optional<Application> findByStudentIdAndInternshipId(int studentId, int internshipId);
	boolean existsByStudentIdAndInternshipId(int studentId, int internshipId);
}
