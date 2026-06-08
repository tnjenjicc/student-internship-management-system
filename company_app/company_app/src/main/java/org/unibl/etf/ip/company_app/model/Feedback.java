package org.unibl.etf.ip.company_app.model;

public class Feedback {

    private int id;
    private int studentId;
    private String studentName;
    private int internshipId;
    private String internshipName;
    private String comment;
    private int gradeCompany;
    private int gradeFaculty;
    private String updatedAt;
    
	public Feedback() {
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

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public int getGradeCompany() {
		return gradeCompany;
	}

	public void setGradeCompany(int gradeCompany) {
		this.gradeCompany = gradeCompany;
	}

	public int getGradeFaculty() {
		return gradeFaculty;
	}

	public void setGradeFaculty(int gradeFaculty) {
		this.gradeFaculty = gradeFaculty;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}
	
}
