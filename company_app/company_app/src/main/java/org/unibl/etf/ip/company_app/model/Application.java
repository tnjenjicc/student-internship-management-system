package org.unibl.etf.ip.company_app.model;

public class Application {

	private int id;
	private int studentId;
	private String studentName;
	private int internshipId;
	private String internshipName;
	private String status;
	private String appliedAt;
	
	public Application() {
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getInternshipId() {
		return internshipId;
	}

	public void setInternshipId(int internshipId) {
		this.internshipId = internshipId;
	}

	public String getInternshipName() {
		return internshipName;
	}

	public void setInternshipName(String internshipName) {
		this.internshipName = internshipName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAppliedAt() {
		return appliedAt;
	}

	public void setAppliedAt(String appliedAt) {
		this.appliedAt = appliedAt;
	}

	
}
