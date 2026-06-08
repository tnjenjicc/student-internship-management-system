package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.company_app.model.Internship;
import org.unibl.etf.ip.company_app.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;



public class InternshipService {

	public Internship getById(int id, String token) throws IOException {
		return ApiClient.get("/internships/" + id, Internship.class, token);
	}
	
	public List<Internship> getByCompany(int companyId, String token) throws IOException {
		return ApiClient.get("/internships/company/" + companyId, new TypeReference<List<Internship>>() {}, token);
	}
	
	public Internship create(int companyId, Map<String, Object> data, String token) throws IOException { 
		return ApiClient.post("/internships/company/" + companyId, data, Internship.class, token);
	}
	
	public Internship update(int id, Map<String, Object> data, String token) throws IOException { 
		return ApiClient.put("/internships/" + id, data, Internship.class, token);
	}
	
	public void delete(int id, String token) throws IOException {
		ApiClient.delete("/internships/" + id, token);
	}

	
	public void toggleActive(int id, String token) throws IOException {
	    ApiClient.put("/internships/" + id + "/toggle-active", token);
	}

}
