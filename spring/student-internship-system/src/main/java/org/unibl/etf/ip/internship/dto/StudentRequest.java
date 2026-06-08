package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentRequest {

	@NotBlank
	private String firstName;
	@NotBlank
	private String lastName;
	@Email
	private String email;
	private String phone;
	private LocalDate birthDate;
	private String address;
	
	
	private String username;
	private String password;
	

}
