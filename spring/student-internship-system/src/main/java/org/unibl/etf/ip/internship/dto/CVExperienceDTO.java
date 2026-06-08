package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CVExperienceDTO {
	private Integer id;
	@NotBlank
	private String company;
	@NotBlank
	private String position;
	private LocalDate dateFrom;
	private LocalDate dateTo;
	private String description;
}
