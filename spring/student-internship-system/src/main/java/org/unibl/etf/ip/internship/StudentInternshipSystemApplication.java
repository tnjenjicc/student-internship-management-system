package org.unibl.etf.ip.internship;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class StudentInternshipSystemApplication {

	public static void main(String[] args) {
		//System.out.println(new BCryptPasswordEncoder().encode("password123"));
		SpringApplication.run(StudentInternshipSystemApplication.class, args);
	}

}
