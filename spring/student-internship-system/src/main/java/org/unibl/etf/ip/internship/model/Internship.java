package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the internships database table.
 * 
 */
@Entity
@Table(name="internships")
@NamedQuery(name="Internship.findAll", query="SELECT i FROM Internship i")
public class Internship implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int id;
	
	@ManyToOne @JoinColumn(name = "company_id", nullable = false)
    private Company company;

	@Column(columnDefinition = "tinyint(1)")
	private boolean active;

	@Column(columnDefinition = "TEXT")
	private String conditions;

	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt = LocalDateTime.now();

	@Column(columnDefinition = "TEXT", nullable = false)
	private String description;

	private String name;

	@Column(name="period_from")
	private LocalDate periodFrom;

	@Column(name="period_to")
	private LocalDate periodTo;

	private int places;

	private String tehnology;

	public Internship() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	public boolean getActive() {
		return this.active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}


	public String getConditions() {
		return this.conditions;
	}

	public void setConditions(String conditions) {
		this.conditions = conditions;
	}

	public LocalDateTime getCreatedAt() {
		return this.createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getPeriodFrom() {
		return this.periodFrom;
	}

	public void setPeriodFrom(LocalDate periodFrom) {
		this.periodFrom = periodFrom;
	}

	public LocalDate getPeriodTo() {
		return this.periodTo;
	}

	public void setPeriodTo(LocalDate periodTo) {
		this.periodTo = periodTo;
	}

	public int getPlaces() {
		return this.places;
	}

	public void setPlaces(int places) {
		this.places = places;
	}

	public String getTehnology() {
		return this.tehnology;
	}

	public void setTehnology(String tehnology) {
		this.tehnology = tehnology;
	}

}