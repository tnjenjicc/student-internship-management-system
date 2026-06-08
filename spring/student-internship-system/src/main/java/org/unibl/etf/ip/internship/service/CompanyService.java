package org.unibl.etf.ip.internship.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.CompanyRequest;
import org.unibl.etf.ip.internship.dto.CompanyResponse;
import org.unibl.etf.ip.internship.dto.InternshipResponse;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Internship;
import org.unibl.etf.ip.internship.model.User;
import org.unibl.etf.ip.internship.repository.CompanyRepository;
import org.unibl.etf.ip.internship.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanyService {

	private final CompanyRepository companyRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public List<CompanyResponse> getAll() {
		return companyRepository.findAll().stream()
											.map(this::toResponse).collect(Collectors.toList());
	}
	
	
	public List<CompanyResponse> getActive() {
		return companyRepository.findByActive(true).stream()
													.map(this::toResponse).collect(Collectors.toList());
	}
	
	
	public List<CompanyResponse> search(String query) {
		return companyRepository.search(query).stream()
												.map(this::toResponse).collect(Collectors.toList());
	}
	
	public CompanyResponse getById(int id) {
		return toResponse(findById(id));
	}
	
	
	public CompanyResponse getByUserId(int userId) {
		return toResponse(companyRepository.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Kompanija nije pronadjena")));
				
	}
	
	 @Transactional
	 public CompanyResponse create(CompanyRequest req) {
		 if (req.getUsername() == null || req.getUsername().isBlank() ||
			        req.getPassword() == null || req.getPassword().isBlank()) {
			        throw new RuntimeException("Korisničko ime i lozinka su obavezni.");
			    }
		 
		 if (userRepository.existsByUsername(req.getUsername())) {
			 throw new RuntimeException("Korisnicko ime vec postoji");
		 }
		 
		 User user = new User();
		 user.setUsername(req.getUsername());
		 user.setPassword(passwordEncoder.encode(req.getPassword()));
		 //user.setPassword(req.getPassword());
		 user.setRole("COMPANY");
		 user.setActive(false); 
		 userRepository.save(user);

		 Company company = new Company();
		 company.setUser(user);
		 company.setName(req.getName());
		 company.setDescription(req.getDescription());
		 company.setWebSite(req.getWebSite());
		 company.setAddress(req.getAddress());
		 company.setActive(false);
		 
		 return toResponse(companyRepository.save(company));
	 }
	 
	 
	 @Transactional
	 public CompanyResponse update(int id, CompanyRequest req) {
		 Company company = findById(id);
	     company.setName(req.getName());
	     company.setDescription(req.getDescription());
	     company.setWebSite(req.getWebSite());
	     company.setAddress(req.getAddress());
	     return toResponse(companyRepository.save(company));
    }
	
	
	@Transactional
	public void delete(int id) {
		companyRepository.deleteById(id);
	}


    @Transactional
    public void setActive(int id, boolean active) {
        Company company = findById(id);
        company.setActive(active);
        company.getUser().setActive(active);
        userRepository.save(company.getUser());
        companyRepository.save(company);
    }
	
	
	
	
	

	

	

	

	
	
	
	
	
	
	
	
	
	
	public CompanyResponse toResponse(Company c) {
		CompanyResponse r = new CompanyResponse();
        r.setId(c.getId());
        r.setUserId(c.getUser().getId());
        r.setName(c.getName());
        r.setDescription(c.getDescription());
        r.setWebSite(c.getWebSite());
        r.setAddress(c.getAddress());
        r.setActive(c.getActive());
        r.setCreatedAt(c.getCreatedAt());
        return r;
		
	}
	
	public Company findById(int id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found: " + id));
    }

}
