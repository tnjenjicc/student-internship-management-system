package org.unibl.etf.ip.internship.dto;

import java.time.LocalDateTime;


import lombok.Data;

@Data
public class ApplicationResponse {

	private int id;
	private int studentId;
	private String studentName;
	private int internshipId;
	private String internshipName;
	private String status;
	private LocalDateTime appliedAt;
}
