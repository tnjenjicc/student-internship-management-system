package org.unibl.etf.ip.internship.service;

import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.unibl.etf.ip.internship.dto.MessageResponse;
import org.unibl.etf.ip.internship.model.User;
import org.unibl.etf.ip.internship.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	 public void changePassword(int id, String currentPassword, String newPassword) {

	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));

	        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
	            throw new RuntimeException("Trenutna lozinka nije ispravna.");
	        }

	        if (newPassword == null || newPassword.length() < 6) {
	            throw new RuntimeException("Nova lozinka mora imati najmanje 6 karaktera.");
	        }

	        user.setPassword(passwordEncoder.encode(newPassword));
	        userRepository.save(user);
	    }
}
