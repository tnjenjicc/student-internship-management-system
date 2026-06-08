package org.unibl.etf.ip.internship.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the companies database table.
 * 
 */
@Entity
@Table(name="companies")
@NamedQuery(name="Company.findAll", query="SELECT c FROM Company c")
public class Company implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private int id;

	@Column(nullable = false)
	private boolean active;

	@Column(length = 255)
	private String address;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="created_at")
	private LocalDateTime createdAt = LocalDateTime.now();

	@Column(name="description")
	private String description;

	@Column(name="name")
	private String name;

	@Column(name="web_site")
	private String webSite;

	//bi-directional many-to-one association to User
	@OneToOne
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	private User user;

	public Company() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public boolean getActive() {
		return this.active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public String getWebSite() {
		return this.webSite;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public User getUser() {
		return this.user;
	}

	public void setUser(User user) {
		this.user = user;
	}

}