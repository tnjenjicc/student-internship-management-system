package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the cv_internship database table.
 * 
 */
@Entity
@Table(name="cv_internship")
@NamedQuery(name="CvInternship.findAll", query="SELECT c FROM CvInternship c")
public class CvInternship implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false, length = 200)
	private String company;

	@ManyToOne @JoinColumn(name = "cv_id", nullable = false)
	private CV cv;

	@Temporal(TemporalType.DATE)
	@Column(name="date_from")
	private LocalDate dateFrom;

	@Temporal(TemporalType.DATE)
	@Column(name="date_to")
	private LocalDate dateTo;

	@Lob
	private String description;

	public CvInternship() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCompany() {
		return this.company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public CV getCv() {
		return this.cv;
	}

	public void setCv(CV cv) {
		this.cv = cv;
	}

	public LocalDate getDateFrom() {
		return this.dateFrom;
	}

	public void setDateFrom(LocalDate dateFrom) {
		this.dateFrom = dateFrom;
	}

	public LocalDate getDateTo() {
		return this.dateTo;
	}

	public void setDateTo(LocalDate dateTo) {
		this.dateTo = dateTo;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}