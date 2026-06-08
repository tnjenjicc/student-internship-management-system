package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.List;

import org.unibl.etf.ip.company_app.model.WorkDiary;
import org.unibl.etf.ip.company_app.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class WorkDiaryService {

	public List<WorkDiary> getByStudent(int studentId, String token) throws IOException {
		return ApiClient.get("/diary/student/" + studentId, new TypeReference<List<WorkDiary>>() {}, token);
				
	}
	
	public List<WorkDiary> getByStudentAndInternship(int studentId, int internshipId, String token) throws IOException {
		return ApiClient.get("/diary/student/" + studentId + "/internship/" + internshipId, new TypeReference<List<WorkDiary>>() {}, token);
				
	}

}
