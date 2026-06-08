package org.unibl.etf.ip.internship.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class InternshipResponse {
	
	private int id;
	private int companyId;
	private String companyName;
	private String name;
	private String description;
	private String technology;
	private LocalDate periodFrom;
	private LocalDate periodTo;
	private String conditions;
	private int places;
	private boolean active;
	private LocalDateTime createdAt;
	
	
	

}
