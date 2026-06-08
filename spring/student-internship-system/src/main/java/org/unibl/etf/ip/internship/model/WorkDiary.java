package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the work_diary database table.
 * 
 */
@Entity
@Table(name="work_diary")
@NamedQuery(name="WorkDiary.findAll", query="SELECT w FROM WorkDiary w")
public class WorkDiary implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Lob
	private String activities;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="created_at")
	private LocalDateTime createdAt = LocalDateTime.now();

	@Temporal(TemporalType.DATE)
	@Column(name="date_from")
	private LocalDate dateFrom;

	@Temporal(TemporalType.DATE)
	@Column(name="date_to")
	private LocalDate dateTo;

	@ManyToOne @JoinColumn(name = "internship_id", nullable = false)
    private Internship internship;

	@ManyToOne @JoinColumn(name = "student_id", nullable = false)
    private Student student;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="updated_at")
	private LocalDateTime updatedAt = LocalDateTime.now();

	@Column(nullable = false)
	private int week;

	public WorkDiary() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getActivities() {
		return activities;
	}

	public void setActivities(String activities) {
		this.activities = activities;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDate getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(LocalDate dateFrom) {
		this.dateFrom = dateFrom;
	}

	public LocalDate getDateTo() {
		return dateTo;
	}

	public void setDateTo(LocalDate dateTo) {
		this.dateTo = dateTo;
	}

	public Internship getInternship() {
		return internship;
	}

	public void setInternship(Internship internship) {
		this.internship = internship;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public int getWeek() {
		return week;
	}

	public void setWeek(int week) {
		this.week = week;
	}

	
}