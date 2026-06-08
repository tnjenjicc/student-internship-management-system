package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the cv database table.
 * 
 */
@Entity
@NamedQuery(name="CV.findAll", query="SELECT c FROM CV c")
public class CV implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

    @OneToOne
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    private Student student;

	@Lob
	private String summary;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="updated_at")
	private LocalDateTime updatedAt;
	
    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CvEducation> education = new ArrayList<>();

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CvExperience> experience = new ArrayList<>();

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CvInternship> internships = new ArrayList<>();

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CvSkill> skills = new ArrayList<>();

    @OneToMany(mappedBy = "cv", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CvInterest> interests = new ArrayList<>();

	public CV() {
	}
	
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Student getStudent() {
		return this.student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public String getSummary() {
		return this.summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public LocalDateTime getUpdatedAt() {
		return this.updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public List<CvEducation> getEducation() {
		return education;
	}

	public void setEducation(List<CvEducation> education) {
		this.education = education;
	}

	public List<CvExperience> getExperience() {
		return experience;
	}

	public void setExperience(List<CvExperience> experience) {
		this.experience = experience;
	}

	public List<CvInternship> getInternships() {
		return internships;
	}

	public void setInternships(List<CvInternship> internships) {
		this.internships = internships;
	}

	public List<CvSkill> getSkills() {
		return skills;
	}

	public void setSkills(List<CvSkill> skills) {
		this.skills = skills;
	}

	public List<CvInterest> getInterests() {
		return interests;
	}

	public void setInterests(List<CvInterest> interests) {
		this.interests = interests;
	}

	
	
}