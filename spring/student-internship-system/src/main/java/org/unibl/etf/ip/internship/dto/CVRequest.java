package org.unibl.etf.ip.internship.dto;

import java.util.List;

import lombok.Data;

@Data
public class CVRequest {

	private String summary;
	private List<CVEducationDTO> education;
	private List<CVExperienceDTO> experience;
	private List<CVInternshipDTO> internships;
	private List<CVSkillsDTO> skills;
	private List<CVInterestsDTO> interests;

}
