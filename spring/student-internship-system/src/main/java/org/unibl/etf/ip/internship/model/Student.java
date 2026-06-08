package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the students database table.
 * 
 */
@Entity
@Table(name="students")
@NamedQuery(name="Student.findAll", query="SELECT s FROM Student s")
public class Student implements Serializable {
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String address;

	@Column(name="birth_date")
	private LocalDate birthDate;

	@Column(name="created_at")
	private LocalDateTime createdAt = LocalDateTime.now();

	private String email;

	@Column(name="firt_name")
	private String firtName;

	@Column(name="image_path")
	private String imagePath;

	@Column(name="last_name")
	private String lastName;

	private String phone;

	//bi-directional many-to-one association to User
	@OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
	private User user;

	public Student() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public LocalDate getBirthDate() {
		return this.birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public LocalDateTime getCreatedAt() {
		return this.createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFirtName() {
		return this.firtName;
	}

	public void setFirtName(String firtName) {
		this.firtName = firtName;
	}

	public String getImagePath() {
		return this.imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	
    //helper
    public String getFullName() {
        return firtName + " " + lastName;
    }

}