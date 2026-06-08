package org.unibl.etf.ip.company_app.service;

import java.io.IOException;
import java.util.Map;

import org.unibl.etf.ip.company_app.model.LoginResponse;
import org.unibl.etf.ip.company_app.util.ApiClient;


public class AuthService {

	public LoginResponse login(String username, String password) throws IOException {
		Map<String, String> body = Map.of("username", username, "password", password);
		return ApiClient.post("/auth/login", body, LoginResponse.class, null);
	}

}
