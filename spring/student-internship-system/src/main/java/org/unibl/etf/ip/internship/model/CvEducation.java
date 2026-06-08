package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the cv_education database table.
 * 
 */
@Entity
@Table(name="cv_education")
@NamedQuery(name="CvEducation.findAll", query="SELECT c FROM CvEducation c")
public class CvEducation implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

    @ManyToOne @JoinColumn(name = "cv_id", nullable = false)
    private CV cv;

	private String degree;

	@Lob
	private String description;

	@Column(name="end_year")
	private Integer endYear;

    @Column(nullable = false, length = 200)
	private String institution;

    @Column(length = 100)
	private String major;

	@Column(name="start_year")
	private Integer startYear;

	public CvEducation() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public CV getCv() {
		return this.cv;
	}

	public void setCv(CV cv) {
		this.cv = cv;
	}

	public String getDegree() {
		return this.degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getEndYear() {
		return this.endYear;
	}

	public void setEndYear(Integer endYear) {
		this.endYear = endYear;
	}

	public String getInstitution() {
		return this.institution;
	}

	public void setInstitution(String institution) {
		this.institution = institution;
	}

	public String getMajor() {
		return this.major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public Integer getStartYear() {
		return this.startYear;
	}

	public void setStartYear(Integer startYear) {
		this.startYear = startYear;
	}

}