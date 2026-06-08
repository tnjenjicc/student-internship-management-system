package org.unibl.etf.ip.internship.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
	@NotBlank(message =  "Username is necessarily")
	private String username;
	
	@NotBlank(message =  "Password is necessarily")
	private String password;

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	
	
	
}
