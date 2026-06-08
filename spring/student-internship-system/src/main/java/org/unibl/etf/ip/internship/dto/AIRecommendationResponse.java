package org.unibl.etf.ip.internship.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class AIRecommendationResponse {
	private int internshipId;
	private String internshipName;
	private String companyName;
	private String technologies;
	private BigDecimal score;
	private String reasoning;
	private LocalDate periodFrom;
	private LocalDate periodTo;
}
