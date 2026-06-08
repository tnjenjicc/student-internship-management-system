package org.unibl.etf.ip.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.unibl.etf.ip.internship.model.CV;

public interface CVRepository extends JpaRepository<CV, Integer> {
	Optional<CV> findByStudentId(int studentId);
}
