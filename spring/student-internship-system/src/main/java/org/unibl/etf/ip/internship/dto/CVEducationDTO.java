package org.unibl.etf.ip.internship.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CVEducationDTO {
	private Integer id;
	@NotBlank
	private String institution;
	private String degree;
	private String major;
	private Integer startYear;
	private Integer endYear;
	private String description;
}
