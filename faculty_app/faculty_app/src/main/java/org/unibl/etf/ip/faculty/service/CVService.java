package org.unibl.etf.ip.faculty.service;

import java.io.IOException;
import java.util.Map;

import org.unibl.etf.ip.faculty.util.ApiClient;

public class CVService {

	public Map<?, ?> getStudentCV(int studentId, String token) throws IOException {
		return ApiClient.get("/cv/student/" + studentId, Map.class, token);
	}

}
