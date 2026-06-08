package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the application database table.
 * 
 */
@Entity
@NamedQuery(name="Application.findAll", query="SELECT a FROM Application a")
public class Application implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int id;

	@Column(name = "applied_at", updatable = false)
    private LocalDateTime appliedAt = LocalDateTime.now();

	@ManyToOne
    @JoinColumn(name = "internship_id")
    private Internship internship;

	private String status;

	@ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

	@Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

	public Application() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDateTime getAppliedAt() {
		return this.appliedAt;
	}

	public void setAppliedAt(LocalDateTime appliedAt) {
		this.appliedAt = appliedAt;
	}

	public Internship getInternship() {
		return this.internship;
	}

	public void setInternship(Internship internship) {
		this.internship = internship;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Student getStudent() {
		return this.student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public LocalDateTime getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}