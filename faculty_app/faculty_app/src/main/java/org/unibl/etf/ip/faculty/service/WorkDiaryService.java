package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.unibl.etf.ip.faculty.model.WorkDiary;
import org.unibl.etf.ip.faculty.util.ApiClient;

import com.fasterxml.jackson.core.type.TypeReference;

public class WorkDiaryService {

	public List<WorkDiary> getByStudent(int studentId, String token) throws IOException {
		return ApiClient.get("/diary/student/" + studentId, new TypeReference<List<WorkDiary>>() {}, token);
	}
	

	public List<WorkDiary> getByStudentAndInternship(int studentId, int internshipId, String token) throws IOException {
		return ApiClient.get("/diary/student/" + studentId + "/internship/" + internshipId, new TypeReference<List<WorkDiary>>() {}, token);
	}
	
	
}
