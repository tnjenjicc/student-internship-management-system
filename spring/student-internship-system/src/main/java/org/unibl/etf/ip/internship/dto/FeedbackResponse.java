package org.unibl.etf.ip.internship.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class FeedbackResponse {

	private int id;
	private int studentId;
	private String studentName;
	private int internshipId;
	private String internshipName;
	private String comment;
	private int gradeCompany;
	private int gradeFaculty;
	private LocalDateTime updatedAt;

}
