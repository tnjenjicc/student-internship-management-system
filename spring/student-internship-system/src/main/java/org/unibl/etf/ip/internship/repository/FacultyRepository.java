package org.unibl.etf.ip.internship.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.unibl.etf.ip.internship.model.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Integer> {
	Optional<Faculty> findByUserId(int userId);
}
