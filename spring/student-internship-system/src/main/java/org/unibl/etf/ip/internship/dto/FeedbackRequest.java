package org.unibl.etf.ip.internship.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FeedbackRequest {

	@NotNull
	private int studentId;
	@NotNull
	private int internshipId;
	private String comment;
	@Min(1) @Max(10)
	private Integer  gradeCompany;
	@Min(1) @Max(10)
	private Integer  gradeFaculty;

}
