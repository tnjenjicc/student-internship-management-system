package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WorkDiaryRequest {
	
	@NotNull
	private int internshipId;
	@NotNull @Min(1)
	private int week;
	@NotNull
	private LocalDate dateFrom;
	@NotNull
	private LocalDate dateTo;
	@NotBlank
	private String activities;

}
