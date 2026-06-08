package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the cv_skills database table.
 * 
 */
@Entity
@Table(name="cv_skills")
@NamedQuery(name="CvSkill.findAll", query="SELECT c FROM CvSkill c")
public class CvSkill implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne @JoinColumn(name = "cv_id", nullable = false)
	private CV cv;

	@Enumerated(EnumType.STRING)
	private SkillLevel level;

	@Column(nullable = false, length = 200)
	private String name;

	public CvSkill() {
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




	public SkillLevel getLevel() {
		return level;
	}

	public void setLevel(SkillLevel level) {
		this.level = level;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
    public enum SkillLevel {
        BEGINNER, INTERMEDIATE, ADVANCED, EXPERT
    }

}