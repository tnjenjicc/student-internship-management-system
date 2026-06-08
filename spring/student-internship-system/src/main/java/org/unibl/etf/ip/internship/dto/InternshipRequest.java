package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;
import java.util.Date;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InternshipRequest {
	@NotBlank
	private String name;
	@NotBlank
	private String description;
	private String technology;
	private LocalDate periodFrom;
	private LocalDate periodTo;
	private String conditions;
	@Min(1)
	private int places = 1;
	private Boolean active;
}
