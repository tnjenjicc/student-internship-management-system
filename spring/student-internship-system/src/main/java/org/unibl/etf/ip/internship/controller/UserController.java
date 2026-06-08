package org.unibl.etf.ip.internship.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.unibl.etf.ip.internship.dto.MessageResponse;
import org.unibl.etf.ip.internship.model.User;
import org.unibl.etf.ip.internship.repository.UserRepository;
import org.unibl.etf.ip.internship.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	private final PasswordEncoder passwordEncoder;
	
	@PutMapping("/{id}/password")
	public ResponseEntity<MessageResponse> changePassword(@PathVariable int id, @RequestBody Map<String, String> body) {
		try {
            userService.changePassword(id, body.get("currentPassword"), body.get("newPassword"));

            return ResponseEntity.ok(new MessageResponse("Lozinka uspjesno promijenjena."));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
	}

}
