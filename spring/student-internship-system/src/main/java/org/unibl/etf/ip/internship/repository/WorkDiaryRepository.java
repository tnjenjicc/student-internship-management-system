package org.unibl.etf.ip.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.WorkDiary;

import jakarta.persistence.criteria.CriteriaBuilder.In;

@Repository
public interface WorkDiaryRepository extends JpaRepository<WorkDiary, Integer>{
	List<WorkDiary> findByStudentIdAndInternshipIdOrderByWeek(Integer studentId, Integer internshipId);
	List<WorkDiary> findByStudentId(Integer studentId);
	List<WorkDiary> findByInternshipId(Integer internshipId);
	
}
