package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.company_app.model.Application;
import org.unibl.etf.ip.company_app.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class ApplicationService {

	public List<Application> getByInternship(int internshipId, String token) throws IOException{
		return ApiClient.get("/applications/internship/" + internshipId, new TypeReference<List<Application>>() {}, token);
	}
	
	public Application updateStatus(int id, String status, String token) throws IOException {
	    return ApiClient.put("/applications/" + id + "/status", Map.of("status", status), Application.class, token);
	}
}
