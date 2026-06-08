package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the cv_interests database table.
 * 
 */
@Entity
@Table(name="cv_interests")
@NamedQuery(name="CvInterest.findAll", query="SELECT c FROM CvInterest c")
public class CvInterest implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne @JoinColumn(name = "cv_id", nullable = false)
	private CV cv;

	@Column(nullable = false, length = 200)
	private String name;

	public CvInterest() {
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

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

}