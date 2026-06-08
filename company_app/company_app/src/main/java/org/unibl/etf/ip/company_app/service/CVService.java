package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.Map;

import org.unibl.etf.ip.company_app.util.ApiClient;

public class CVService {

	public Map<?, ?> getByStudent(int studentId, String token) throws IOException {
		return ApiClient.get("/cv/student/" + studentId, Map.class, token);
	}

}
