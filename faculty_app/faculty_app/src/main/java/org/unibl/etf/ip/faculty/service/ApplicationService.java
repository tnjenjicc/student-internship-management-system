package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.faculty.model.Application;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class ApplicationService {

	public List<Application> getByStudent(int studentId, String token) throws IOException{
		return ApiClient.get("/applications/student/" + studentId, new TypeReference<List<Application>>() {}, token);
	}
	
	public List<Application> getByInternship(int internshipId, String token) throws IOException{
		return ApiClient.get("/applications/internship/" + internshipId, new TypeReference<List<Application>>() {}, token);
	}
	
	
	public Application updateStatus(int id, String status, String token) throws IOException {
		return ApiClient.put("/applications/" + id + "/status?status=" + status, null, Application.class, token);
	}

	public Map<?, ?> saveGrade(int applicationId, Integer grade, String feedback, String token) throws IOException {
		return ApiClient.put("/applications/" + applicationId + "/grade", Map.of("grade", grade, "feedback", feedback != null ? feedback : ""), Map.class,token);
	}
	

}
