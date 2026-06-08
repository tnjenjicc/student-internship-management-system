package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.faculty.model.Internship;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class InternshipService {

	public List<Internship> getAll(String token) throws IOException{
		return ApiClient.get("/internships?activeOnly=false", new TypeReference<List<Internship>>() {}, token);
	}
	
	public Internship getById(int id, String token) throws IOException {
		return ApiClient.get("/internships/" + id, Internship.class, token);
	}
	
	public List<Internship> search(String q, String token) throws IOException{
		return ApiClient.get("/internships?search=" + ApiClient.encode(q) + "&activeOnly=false", new TypeReference<List<Internship>>() {}, token);
	}

}
