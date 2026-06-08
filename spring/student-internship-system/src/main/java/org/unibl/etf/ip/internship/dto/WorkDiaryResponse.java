package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class WorkDiaryResponse {


	private int id;
	private int studentId;
	private String studentName;
	private int internshipId;
	private String internshipName;
	private int week;
	private LocalDate dateFrom;
	private LocalDate dateTo;
	private String activities;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
