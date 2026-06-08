package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import javax.servlet.http.Part;

import org.unibl.etf.ip.faculty.model.Student;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StudentService {


	public List<Student> getAll(String token) throws IOException{
		return ApiClient.get("/students", new TypeReference<List<Student>>() {}, token);
	}
	
	public Student getById(int id, String token) throws IOException {
		return ApiClient.get("/students/" + id, Student.class, token);
	}
	
	public Student create(Map<String, Object> data, String token) throws IOException {
		return ApiClient.post("/students", data, Student.class, token);
	}
	
	public Student update(int id, Map<String, Object> data, String token) throws IOException {
		return ApiClient.put("/students/" + id, data, Student.class, token);
	}
	
	
	public void delete(int id, String token) throws IOException {
		ApiClient.delete("/students/" + id, token);
	}
	
	public int importFromCSV(Part filePart, String token) throws IOException {
        try (InputStream is = filePart.getInputStream()) {
            String fileName = filePart.getSubmittedFileName() != null ? filePart.getSubmittedFileName() : "students.csv";


            String response = ApiClient.postMultipart(
                    "/students/import-csv",
                    "file", 
                    is,
                    fileName,
                    token
            );
 
            
            ObjectMapper mapper =new ObjectMapper();
            Map<String, Integer> result = mapper.readValue(response, new TypeReference<Map<String, Integer>>() {});
            return result.getOrDefault("imported", 0);
 
        } catch (Exception e) {
            throw new IOException("Greska pri importu CSV: " + e.getMessage(), e);
        }
    }
}
