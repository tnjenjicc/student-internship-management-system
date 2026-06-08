package org.unibl.etf.ip.internship.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	Optional<Student> findByUserId(int userId);
	Optional<Student> findByEmail(String email);
	
	
	
	@Query("SELECT s FROM Student s WHERE " +
	           "LOWER(s.firtName) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
	           "LOWER(s.lastName) LIKE LOWER(CONCAT('%',:q,'%')) OR " +
	           "LOWER(s.email) LIKE LOWER(CONCAT('%',:q,'%'))")
	List<Student> search(@Param("q") String query);
}
