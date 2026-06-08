package org.unibl.etf.ip.internship.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CompanyResponse {

	
	private int id;
	private int userId;
	private String name;
	private String description;
	private String webSite;
	private String address;
	private boolean active;
	private LocalDateTime createdAt;
	



}
