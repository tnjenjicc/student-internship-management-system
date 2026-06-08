package org.unibl.etf.ip.internship.service;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.CVEducationDTO;
import org.unibl.etf.ip.internship.dto.CVExperienceDTO;
import org.unibl.etf.ip.internship.dto.CVInterestsDTO;
import org.unibl.etf.ip.internship.dto.CVInternshipDTO;
import org.unibl.etf.ip.internship.dto.CVRequest;
import org.unibl.etf.ip.internship.dto.CVResponse;
import org.unibl.etf.ip.internship.dto.CVSkillsDTO;
import org.unibl.etf.ip.internship.model.CV;
import org.unibl.etf.ip.internship.model.CvEducation;
import org.unibl.etf.ip.internship.model.CvExperience;
import org.unibl.etf.ip.internship.model.CvInterest;
import org.unibl.etf.ip.internship.model.CvInternship;
import org.unibl.etf.ip.internship.model.CvSkill;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.repository.CVRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CVService {

	private final CVRepository cvRepository;
	private final StudentRepository studentRepository;
	

	public CV getByStudentId(int studentId) {
	    return cvRepository.findByStudentId(studentId)
	            .orElseGet(() -> {
	                CV empty = new CV();
	                empty.setEducation(new ArrayList<>());
	                empty.setExperience(new ArrayList<>());
	                empty.setInternships(new ArrayList<>());
	                empty.setSkills(new ArrayList<>());
	                empty.setInterests(new ArrayList<>());
	                return empty;
	            });
	}
	
	public boolean hasCV(int studentId) {
		return cvRepository.findByStudentId(studentId).isPresent();
	}
	
	@Transactional
	public CV saveCv(int studentId, CVRequest req) {
		Student student = studentRepository.findById(studentId)
									.orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
		
		CV cv = cvRepository.findByStudentId(studentId)
							.orElseGet(() -> {
								CV newCv = new CV();
								newCv.setStudent(student);
								return newCv;
							});
		
		cv.setSummary(req.getSummary());
		cv.setUpdatedAt(LocalDateTime.now());
		
		
		//brisanje starih podataka i dodavanke novih
		cv.getEducation().clear();
		cv.getExperience().clear();
		cv.getInternships().clear();
		cv.getInterests().clear();
		cv.getSkills().clear();
	
		cv = cvRepository.save(cv);
		
		
		if(req.getEducation() != null) {
			for (CVEducationDTO dto : req.getEducation()) {
                CvEducation e = new CvEducation();
                e.setCv(cv);
                e.setInstitution(dto.getInstitution());
                e.setDegree(dto.getDegree());
                e.setMajor(dto.getMajor());
                e.setStartYear(dto.getStartYear());
                e.setEndYear(dto.getEndYear());
                e.setDescription(dto.getDescription());
                cv.getEducation().add(e);
            }
		}
		
		if(req.getExperience() != null) {
			for (CVExperienceDTO dto : req.getExperience()) {
                CvExperience e = new CvExperience();
                e.setCv(cv);
                e.setCompany(dto.getCompany());
                e.setPosition(dto.getPosition());
                e.setDateFrom(dto.getDateFrom());
                e.setDateTo(dto.getDateTo());
                e.setDescription(dto.getDescription());
                cv.getExperience().add(e);
            }
		}
		
		if(req.getInternships() != null) {
			for (CVInternshipDTO dto : req.getInternships()) {
                CvInternship e = new CvInternship();
                e.setCv(cv);
                e.setCompany(dto.getCompany());
                e.setDescription(dto.getDescription());
                e.setDateFrom(dto.getDateFrom());
                e.setDateTo(dto.getDateTo());
                
                cv.getInternships().add(e);
            }
		}
		
		if(req.getSkills() != null) {
			for (CVSkillsDTO dto : req.getSkills()) {
                CvSkill e = new CvSkill();
                e.setCv(cv);
                e.setName(dto.getName());
                if(dto.getLevel() != null) {
                	e.setLevel(CvSkill.SkillLevel.valueOf(dto.getLevel()));
                }
			
                cv.getSkills().add(e);
            }
		}
		
		if(req.getInterests() != null) {
			for (CVInterestsDTO dto : req.getInterests()) {
                CvInterest e = new CvInterest();
                e.setCv(cv);
                e.setName(dto.getName());
                cv.getInterests().add(e);
            }
		}
		
		return cvRepository.save(cv);
		
	}
	
	//kreiranje tekstualnog opisa CV za AI prompt
	public String buildCVText(Integer studentId) {
		CV cv = getByStudentId(studentId);
		Student student = cv.getStudent();
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("Ime i prezime: ").append(student.getFullName()).append("\n");
        if (cv.getSummary() != null) sb.append("Profil: ").append(cv.getSummary()).append("\n");

        sb.append("\nVjestine:\n");
        cv.getSkills().forEach(sk ->
            sb.append("- ").append(sk.getName()).append(" (").append(sk.getLevel()).append(")\n"));

        sb.append("\nInteresovanja:\n");
        cv.getInterests().forEach(i -> sb.append("- ").append(i.getName()).append("\n"));

        sb.append("\nObrazovanje:\n");
        cv.getEducation().forEach(e ->
            sb.append("- ").append(e.getInstitution()).append(", ").append(e.getMajor())
              .append(" (").append(e.getStartYear()).append(" - ")
              .append(e.getEndYear() != null ? e.getEndYear() : "trenutno").append(")\n"));

        sb.append("\nIskustvo:\n");
        cv.getExperience().forEach(e ->
            sb.append("- ").append(e.getPosition()).append(" - ").append(e.getCompany()).append("\n"));

        return sb.toString();
	}
	
	
	
	
	public CVResponse toResponse(CV cv) {
		CVResponse r = new CVResponse();
		r.setId(cv.getId());
		r.setSummary(cv.getSummary());

		r.setEducation(cv.getEducation().stream().map(e -> {
			CVEducationDTO d = new CVEducationDTO();
			d.setId(e.getId());
			d.setInstitution(e.getInstitution());
			d.setDegree(e.getDegree());
			d.setMajor(e.getMajor());
			d.setStartYear(e.getStartYear());
			d.setEndYear(e.getEndYear());
			d.setDescription(e.getDescription());
			return d;
		}).toList());

		r.setExperience(cv.getExperience().stream().map(e -> {
			CVExperienceDTO d = new CVExperienceDTO();
			d.setId(e.getId());
			d.setCompany(e.getCompany());
			d.setPosition(e.getPosition());
			d.setDateFrom(e.getDateFrom());
			d.setDateTo(e.getDateTo());
			d.setDescription(e.getDescription());
			return d;
		}).toList());

		r.setInternships(cv.getInternships().stream().map(e -> {
			CVInternshipDTO d = new CVInternshipDTO();
			d.setId(e.getId());
			d.setCompany(e.getCompany());
			d.setDescription(e.getDescription());
			d.setDateFrom(e.getDateFrom());
			d.setDateTo(e.getDateTo());
			return d;
		}).toList());

		r.setSkills(cv.getSkills().stream().map(e -> {
			CVSkillsDTO d = new CVSkillsDTO();
			d.setId(e.getId());
			d.setName(e.getName());
			d.setLevel(e.getLevel() != null ? e.getLevel().name() : null);
			return d;
		}).toList());

		r.setInterests(cv.getInterests().stream().map(e -> {
			CVInterestsDTO d = new CVInterestsDTO();
			d.setId(e.getId());
			d.setName(e.getName());
			return d;
		}).toList());

		return r;
	}
	
}
