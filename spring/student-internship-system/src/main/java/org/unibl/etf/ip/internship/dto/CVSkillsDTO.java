package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CVSkillsDTO {
	private Integer id;
	@NotBlank
	private String name;
	private String level;

}
