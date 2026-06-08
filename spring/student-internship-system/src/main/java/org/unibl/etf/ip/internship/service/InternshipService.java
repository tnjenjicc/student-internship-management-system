package org.unibl.etf.ip.internship.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.InternshipRequest;
import org.unibl.etf.ip.internship.dto.InternshipResponse;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.repository.CompanyRepository;
import org.unibl.etf.ip.internship.repository.InternshipRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InternshipService {

	private final InternshipRepository internshipRepositoryp;
	private final CompanyRepository companyRepository;
	
	public List<InternshipResponse> getAll() {
		return internshipRepositoryp.findAll().stream()
												.map(this::toResponse).collect(Collectors.toList());
	}
	
	public List<InternshipResponse> getActive() {
		return internshipRepositoryp.findByActive(true).stream()
														.map(this::toResponse).collect(Collectors.toList());
	}
	
	public InternshipResponse getById(int id) {
		return toResponse(findById(id));
	}
	
	public List<InternshipResponse> getByCompany(int comapnyId) {
		return internshipRepositoryp.findByCompanyId(comapnyId).stream()
																.map(this::toResponse).collect(Collectors.toList());
	}
	
	
	
	
	public List<InternshipResponse> search(String query) {
		return internshipRepositoryp.search(query).stream()
													.map(this::toResponse).collect(Collectors.toList());
	}
	
	public List<InternshipResponse> filterByCompany(String comapnyName) {
		return internshipRepositoryp.findByCompanyNameContaining(comapnyName).stream()
																				.map(this::toResponse).collect(Collectors.toList());
	}
	
	public List<InternshipResponse> filterByTechnology(String technology) {
		return internshipRepositoryp.findByTechnologiesContaining(technology).stream()
																				.map(this::toResponse).collect(Collectors.toList());
	}
	
	
	
	@Transactional
	public InternshipResponse create(int companyId, InternshipRequest req) {
		Company company = companyRepository.findById(companyId).orElseThrow(() -> new RuntimeException("Kompanija nije pronadjena"));
        
		Internship internship = new Internship();
		internship.setCompany(company);
		internship.setName(req.getName());
		internship.setDescription(req.getDescription());
		internship.setTehnology(req.getTechnology());
		internship.setPeriodFrom(req.getPeriodFrom());
		internship.setPeriodTo(req.getPeriodTo());
		internship.setConditions(req.getConditions());
		internship.setPlaces(req.getPlaces());
		

        return toResponse(internshipRepositoryp.save(internship));
	}
	
	

    @Transactional
    public InternshipResponse update(int id, InternshipRequest req) {
        Internship internship = findById(id);
        
        internship.setName(req.getName());
		internship.setDescription(req.getDescription());
		internship.setTehnology(req.getTechnology());
		internship.setPeriodFrom(req.getPeriodFrom());
		internship.setPeriodTo(req.getPeriodTo());
		internship.setConditions(req.getConditions());
		internship.setPlaces(req.getPlaces());
		if (req.getActive() != null) internship.setActive(req.getActive());
		
        return toResponse(internshipRepositoryp.save(internship));
    }

    @Transactional
    public void delete(int id) {
        internshipRepositoryp.deleteById(id);
    }
	
	
	
    @Transactional
    public InternshipResponse toggleActive(int id) {
        Internship internship = findById(id);
        internship.setActive(!internship.getActive());
        return toResponse(internshipRepositoryp.save(internship));
    }
	
	
	
	
	
	
	//helpers
	public InternshipResponse toResponse(Internship i) {
		InternshipResponse r = new InternshipResponse();
        r.setId(i.getId());
        r.setCompanyId(i.getCompany().getId());
        r.setCompanyName(i.getCompany().getName());
        r.setName(i.getName());
        r.setDescription(i.getDescription());
        r.setTechnology(i.getTehnology());
        r.setPeriodFrom(i.getPeriodFrom());
        r.setPeriodTo(i.getPeriodTo());
        r.setConditions(i.getConditions());
        r.setPlaces(i.getPlaces());
        r.setActive(i.getActive());
        r.setCreatedAt(i.getCreatedAt());
        return r;
		
	}
	
	public Internship findById(int id) {
        return internshipRepositoryp.findById(id)
                .orElseThrow(() -> new RuntimeException("Praksa nije pronadjena: " + id));
    }
	
	


}
