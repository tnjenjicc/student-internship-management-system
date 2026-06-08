package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.company_app.model.Feedback;
import org.unibl.etf.ip.company_app.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class FeedbackService {

	
	public List<Feedback> getByCompany(int companyId, String token) throws IOException {
		return ApiClient.get("/feedback/company/" + companyId, new TypeReference<List<Feedback>>() {}, token);
	}

	public Feedback save(int companyId, int studentId, int internshipId, String comment, String grade, String token) throws IOException {
		Map<String, Object> body = new HashMap<String, Object>();
		body.put("studentId", studentId);
		body.put("internshipId", internshipId);
		body.put("comment", comment != null ? comment : "");
		try {
			body.put("gradeCompany", Integer.parseInt(grade));
		} catch (Exception e) {
			body.put("gradeCompany", 0);
		}
		return ApiClient.post("/feedback/company/" + companyId, body, Feedback.class, token);
	}
	
}
