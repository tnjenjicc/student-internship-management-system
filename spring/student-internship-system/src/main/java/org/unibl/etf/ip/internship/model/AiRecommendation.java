package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;


/**
 * The persistent class for the ai_recommendation database table.
 * 
 */
@Entity
@Table(name="ai_recommendation")
@NamedQuery(name="AiRecommendation.findAll", query="SELECT a FROM AiRecommendation a")
public class AiRecommendation implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

	@Column(name = "generated_at", updatable = false)
    private LocalDateTime generatedAt = LocalDateTime.now();

	@ManyToOne @JoinColumn(name = "internship_id", nullable = false)
    private Internship internship;

	@Column(columnDefinition = "TEXT")
	private String reasoning;

	@Column(nullable = false, precision = 4, scale = 3)
    private BigDecimal score;

	@ManyToOne @JoinColumn(name = "student_id", nullable = false)
    private Student student;

	public AiRecommendation() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDateTime getGeneratedAt() {
		return generatedAt;
	}

	public void setGeneratedAt(LocalDateTime generatedAt) {
		this.generatedAt = generatedAt;
	}

	public Internship getInternship() {
		return internship;
	}

	public void setInternship(Internship internship) {
		this.internship = internship;
	}

	public String getReasoning() {
		return reasoning;
	}

	public void setReasoning(String reasoning) {
		this.reasoning = reasoning;
	}

	public BigDecimal getScore() {
		return score;
	}

	public void setScore(BigDecimal score) {
		this.score = score;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	

}