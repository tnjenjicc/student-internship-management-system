package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class StudentResponse {

	private int id;
	private int userId;
	private String username;
	private String firstName;
	private String lastName;
	private LocalDate birthDate;
	private String email;
	private String phone;
	private String address;
	private String imagePath;
	private LocalDateTime createdAt;

}
