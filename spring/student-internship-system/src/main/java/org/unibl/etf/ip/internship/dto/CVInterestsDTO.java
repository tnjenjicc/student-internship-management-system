package org.unibl.etf.ip.internship.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CVInterestsDTO {
	private Integer id;
	@NotBlank
	private String name;
}
