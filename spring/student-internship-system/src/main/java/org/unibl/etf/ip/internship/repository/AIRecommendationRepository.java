package org.unibl.etf.ip.internship.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.unibl.etf.ip.internship.model.AiRecommendation;

@Repository
public interface AIRecommendationRepository extends JpaRepository<AiRecommendation, Integer> {
	List<AiRecommendation> findByStudentIdOrderByScoreDesc(int studentId);
	void deleteByStudentId(int studentId);
}
