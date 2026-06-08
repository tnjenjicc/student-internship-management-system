package org.unibl.etf.ip.company_app.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Properties;

public class ApiClient {

    private static final String BASE_URL;
    static final ObjectMapper mapper;

    static {
        Properties props = new Properties();
        try (InputStream is = ApiClient.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (is != null) 
            	props.load(is);
        } catch (IOException e) { 
        	e.printStackTrace(); 
        }
        BASE_URL = props.getProperty("app.backend.url", "http://localhost:8081/api");
        mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.registerModule(new JavaTimeModule());
    }

    public static <T> T get(String path, Class<T> type, String token) throws IOException {
        return parseResponse(open(BASE_URL + path, "GET", token), type);
    }
    
    
    public static <T> T get(String path, TypeReference<T> type, String token) throws IOException {
        return parseResponse(open(BASE_URL + path, "GET", token), type);
    }
    
    public static <T> T post(String path, Object body, Class<T> type, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "POST", token);
        writeBody(c, body); 
        return parseResponse(c, type);
    }
    
    public static <T> T put(String path, Object body, Class<T> type, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "PUT", token);
        writeBody(c, body); 
        return parseResponse(c, type);
    }
    
    public static void put(String path, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "PUT", token);
        int code = c.getResponseCode();
        if (code < 200 || code >= 300) 
            throw new IOException("HTTP " + code);
    }
    
    /*public static <T> T patch(String path, Object body, Class<T> type, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "PATCH", token);
        if (body != null) writeBody(c, body); 
        return parseResponse(c, type);
    }*/
    
    public static void delete(String path, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "DELETE", token);
        int code = c.getResponseCode();
        if (code < 200 || code >= 300) 
        	throw new IOException("HTTP " + code);
    }

    private static void writeBody(HttpURLConnection c, Object body) throws IOException {
        c.setDoOutput(true);
        c.setRequestProperty("Content-Type", "application/json");
        
        try (OutputStream os = c.getOutputStream()) {
            os.write(mapper.writeValueAsBytes(body));
        }
    }
    
    private static HttpURLConnection open(String url, String method, String token) throws IOException {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setRequestMethod(method);
        c.setRequestProperty("Accept", "application/json");
        c.setConnectTimeout(8000);
        c.setReadTimeout(15000);
        if (token != null && !token.isEmpty())
            c.setRequestProperty("Authorization", "Bearer " + token);
        return c;
    }
    
    
    private static <T> T parseResponse(HttpURLConnection c, Class<T> t) throws IOException {
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        if (is == null) 
        	return null;
        
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        
        if (code < 200 || code >= 300) {
            Map<String, String> error = mapper.readValue(body, Map.class);
            throw new IOException(error.get("message"));
        }
        if (t == Void.class || body.isBlank()) 
        	return null;
        return mapper.readValue(body, t);
    }
    
    private static <T> T parseResponse(HttpURLConnection c, TypeReference<T> t) throws IOException {
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        if (is == null) 
        	return null;
        
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        
        if (code < 200 || code >= 300) {
            Map<String, String> error = mapper.readValue(body, Map.class);
            throw new IOException(error.get("message"));
        }
        return mapper.readValue(body, t);
    }
    
    public static String encode(String v) {
        return URLEncoder.encode(v, StandardCharsets.UTF_8);
    }
    
    
    public static ObjectMapper getMapper() { 
    	return mapper; 
    }
}