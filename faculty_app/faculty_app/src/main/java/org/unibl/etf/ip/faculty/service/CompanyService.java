package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.faculty.model.Company;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class CompanyService {


	public List<Company> getAll(String token) throws IOException{
		return ApiClient.get("/companies", new TypeReference<List<Company>>() {}, token);
	}
	
	public Company getById(int id, String token) throws IOException {
		return ApiClient.get("/companies/" + id, Company.class, token);
	}
	
	public Company create(Map<String, Object> data, String token) throws IOException {
		return ApiClient.post("/companies", data, Company.class, token);
	}
	
	public Company update(int id, Map<String, Object> data, String token) throws IOException {
		return ApiClient.put("/companies/" + id, data, Company.class, token);
	}
	
	public void toggleActive(int id, boolean active, String token) throws IOException {
		if (active) {
	        ApiClient.put("/companies/" + id + "/activate", null, Void.class, token);
	    } else {
	        ApiClient.put("/companies/" + id + "/deactivate", null, Void.class, token);
	    }
	}
}
