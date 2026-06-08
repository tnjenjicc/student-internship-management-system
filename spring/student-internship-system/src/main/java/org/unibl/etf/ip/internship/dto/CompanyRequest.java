package org.unibl.etf.ip.internship.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class CompanyRequest {
	
	@NotBlank
	private String name;
	private String description;
	private String webSite;
	private String address;
	

	private String username;
	private String password;


}
