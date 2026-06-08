package org.unibl.etf.ip.internship.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.LoginRequest;
import org.unibl.etf.ip.internship.dto.LoginResponse;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Faculty;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.model.User;
import org.unibl.etf.ip.internship.repository.CompanyRepository;
import org.unibl.etf.ip.internship.repository.FacultyRepository;
import org.unibl.etf.ip.internship.repository.StudentRepository;
import org.unibl.etf.ip.internship.repository.UserRepository;
import org.unibl.etf.ip.internship.security.JwtUtils;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AuthService {

	
	 private final AuthenticationManager authManager;
	 private final UserRepository userRepository;
	 private final StudentRepository studentRepository;
     private final CompanyRepository companyRepository;
     private final FacultyRepository facultyRepository;
     private final PasswordEncoder passwordEncoder;
     private final JwtUtils jwtUtils;
	
	
	public LoginResponse login(LoginRequest req) {
		Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
		
		User user = userRepository.findByUsername(req.getUsername())
									.orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen."));
		
		String token  = jwtUtils.generateToken(user.getUsername());
				
		Integer profileId = null;
		if(user.getRole().equals("STUDENT")) {
			profileId = studentRepository.findByUserId(user.getId()).map(Student::getId).orElse(null);
		}
		else if(user.getRole().equals("COMPANY")) {
			profileId = companyRepository.findByUserId(user.getId()).map(Company::getId).orElse(null);
		} else if(user.getRole().equals("FACULTY")) {
			profileId = facultyRepository.findById(user.getId()).map(Faculty::getId).orElse(null);
		}
		
		return new LoginResponse(token, user.getUsername(), user.getRole(), user.getId(), profileId);
			
		
	}
	

}
