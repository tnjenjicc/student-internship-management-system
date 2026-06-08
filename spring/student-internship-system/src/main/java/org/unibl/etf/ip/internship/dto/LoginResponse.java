package org.unibl.etf.ip.internship.dto;

import lombok.Data;

@Data
public class LoginResponse {
	
	private String token;
	private String username;
	private String role;
	private int userId;
	private int profileId;   //studentId, companyId

	public LoginResponse() {
		// TODO Auto-generated constructor stub
	}

	public LoginResponse(String token, String username, String role, int userId, int profileId) {
		super();
		this.token = token;
		this.username = username;
		this.role = role;
		this.userId = userId;
		this.profileId = profileId;
	}
	
	

}
