package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CVInternshipDTO {
	private Integer id;
	@NotBlank
	private String company;
	private String description;
	private LocalDate dateFrom;
	private LocalDate dateTo;
}
