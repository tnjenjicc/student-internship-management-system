package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.Map;

import org.unibl.etf.ip.faculty.util.ApiClient;

public class FeedbackService {

	public Map<?, ?> saveFeedback(int companyId, Map<String, Object> body, String token) throws IOException {
        return ApiClient.post("/feedback/company/" + companyId, body, Map.class, token);
    }
    
    public Map<?, ?> saveFacultyGrade(int studentId, int internshipId, Integer grade, String token) throws IOException {
        return ApiClient.post("/feedback/student/" + studentId + "/internship/" + internshipId + "/grade", Map.of("grade", grade), Map.class, token);
    }

}
