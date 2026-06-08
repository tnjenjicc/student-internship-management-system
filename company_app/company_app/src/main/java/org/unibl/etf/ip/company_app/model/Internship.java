package org.unibl.etf.ip.company_app.model;


public class Internship {
	
	private int id;
	private int companyId;
	private String companyName;
	private String name;
	private String description;
	private String technology;
	private String periodFrom;
	private String periodTo;
	private String conditions;
	private int places;
	private boolean active;
	private String createdAt;
	

	public Internship() {
		// TODO Auto-generated constructor stub
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getCompanyId() {
		return companyId;
	}


	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}


	public String getCompanyName() {
		return companyName;
	}


	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getTechnology() {
		return technology;
	}


	public void setTechnology(String technology) {
		this.technology = technology;
	}


	public String getPeriodFrom() {
		return periodFrom;
	}


	public void setPeriodFrom(String periodFrom) {
		this.periodFrom = periodFrom;
	}


	public String getPeriodTo() {
		return periodTo;
	}


	public void setPeriodTo(String periodTo) {
		this.periodTo = periodTo;
	}


	public String getConditions() {
		return conditions;
	}


	public void setConditions(String conditions) {
		this.conditions = conditions;
	}


	public int getPlaces() {
		return places;
	}


	public void setPlaces(int places) {
		this.places = places;
	}


	public boolean isActive() {
		return active;
	}


	public void setActive(boolean active) {
		this.active = active;
	}


	public String getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	
}
