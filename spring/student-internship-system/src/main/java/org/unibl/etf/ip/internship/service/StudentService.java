package org.unibl.etf.ip.internship.service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.checkerframework.checker.units.qual.s;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.unibl.etf.ip.internship.dto.CompanyRequest;
import org.unibl.etf.ip.internship.dto.CompanyResponse;
import org.unibl.etf.ip.internship.dto.StudentRequest;
import org.unibl.etf.ip.internship.dto.StudentResponse;
import org.unibl.etf.ip.internship.model.Company;
import org.unibl.etf.ip.internship.model.Student;
import org.unibl.etf.ip.internship.model.User;
import org.unibl.etf.ip.internship.repository.StudentRepository;
import org.unibl.etf.ip.internship.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

	private final StudentRepository studentRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Value("${app.upload.dir}")
    private String uploadDir;
	
	
	@Transactional
	public String uploadPhoto(Integer studentId, MultipartFile file) throws IOException {
		Student student = findById(studentId);
		
		Path dir = Paths.get(uploadDir, "photos");
		Files.createDirectories(dir);
		String filename = "student_" + studentId + "_" + file.getOriginalFilename();
        Path dest = dir.resolve(filename);
        Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
        student.setImagePath("/uploads/photos/" + filename);
        studentRepository.save(student);
        return student.getImagePath();
		
	}
	
	
	
	public List<StudentResponse> getAll() {
		return studentRepository.findAll().stream()
											.map(this::toResponse).collect(Collectors.toList());
	}

	public List<StudentResponse> search(String query) {
		return studentRepository.search(query).stream()
												.map(this::toResponse).collect(Collectors.toList());
	}
	
	public StudentResponse getById(int id) {
		return toResponse(findById(id));
	}
	
	
	public StudentResponse getByUserId(int userId) {
		return toResponse(studentRepository.findByUserId(userId)
				.orElseThrow(() -> new RuntimeException("Student not found")));
				
	}

	@Transactional
	 public StudentResponse create(StudentRequest req) {
		 if (userRepository.existsByUsername(req.getUsername())) {
			 throw new RuntimeException("Korisnicko ime vec postoji: " + req.getUsername());
		 }
		 User user = new User();
		 user.setUsername(req.getUsername());
		 user.setPassword(passwordEncoder.encode(req.getPassword()));
		 user.setRole("STUDENT");
		 user.setActive(true);
		 userRepository.save(user);

		 Student student = new Student();
		 student.setFirtName(req.getFirstName());
		 student.setLastName(req.getLastName());
		 student.setBirthDate(req.getBirthDate());
		 student.setEmail(req.getEmail());
		 student.setPhone(req.getPhone());
		 student.setAddress(req.getAddress());
		 student.setUser(user);
		 return toResponse(studentRepository.save(student));
	 }
	 
	 
	 @Transactional
	 public StudentResponse update(int id, StudentRequest req) {
		 Student student = findById(id);
		 student.setFirtName(req.getFirstName());
		 student.setLastName(req.getLastName());
		 student.setBirthDate(req.getBirthDate());
		 student.setEmail(req.getEmail());
		 student.setPhone(req.getPhone());
		 student.setAddress(req.getAddress());
	     return toResponse(studentRepository.save(student));
   }
	
	
	@Transactional
	public void delete(int id) {
		studentRepository.deleteById(id);
	}

	
	
	@Transactional
    public int importFromCSV(MultipartFile file) throws IOException {
        int count = 0;
        try (Reader reader = new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8);
             CSVParser parser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            for (CSVRecord record : parser) {
                try {
                    String username = record.get("username");
                    if (userRepository.existsByUsername(username)) 
                    	continue;

                    User user = new User();
                    user.setUsername(username);
                    user.setPassword(passwordEncoder.encode(record.get("password")));
                    user.setRole("STUDENT");
                    user.setActive(true);
                    userRepository.save(user);

                    Student student = new Student();
                    student.setUser(user);
                    student.setFirtName(record.get("firstName"));
                    student.setLastName(record.get("lastName"));
                    student.setEmail(record.get("email"));
                    if (record.isMapped("phone")) 
                    	student.setPhone(record.get("phone"));
                    if (record.isMapped("address"))  
                    	student.setAddress(record.get("address"));
                    
                    
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
                    
                    if (record.isMapped("birthDate")) {
                        try {
                        	String dateStr = record.get("birthDate");
                            if (dateStr != null && !dateStr.isBlank()) {
                                student.setBirthDate(LocalDate.parse(dateStr, formatter));
                            }
                        } catch (Exception e) {
                            
                        }
                    }
                    studentRepository.save(student);
                    count++;
                } catch (Exception e) {
                    
                }
            }
        }
        return count;
    }
	

	
	
	
	
	
	//helpers
	private Student findById(Integer id) {
		return studentRepository.findById(id).orElseThrow( () -> new RuntimeException("Student not found: " + id));
	}
	
	public StudentResponse toResponse(Student s) {
		StudentResponse r = new StudentResponse();
        r.setId(s.getId());
        r.setUserId(s.getUser().getId());
        r.setUsername(s.getUser().getUsername());
        r.setFirstName(s.getFirtName());
        r.setLastName(s.getLastName());
        r.setBirthDate(s.getBirthDate());
        r.setEmail(s.getEmail());
        r.setPhone(s.getPhone());
        r.setAddress(s.getAddress());
        r.setImagePath(s.getImagePath());
        r.setCreatedAt(s.getCreatedAt());
        return r;
		
	}


	
}
