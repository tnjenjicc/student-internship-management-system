package org.unibl.etf.ip.faculty.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;




public class ApiClient {

    private static final String BASE_URL;
    private static final OkHttpClient client = new OkHttpClient();
    private static final ObjectMapper mapper;

    static {
        Properties props = new Properties();
        try (InputStream is = ApiClient.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (is != null) 
            	props.load(is);
        } catch (IOException e) { e.printStackTrace(); }
        BASE_URL = props.getProperty("app.backend.url", "http://localhost:8081/api");
        mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
    }

    public static <T> T get(String path, TypeReference<T> type, String token) throws IOException {
        return parseResponse(open(BASE_URL + path, "GET", token), type);
    }
    
    
    public static <T> T get(String path, Class<T> type, String token) throws IOException {
        return parseResponse(open(BASE_URL + path, "GET", token), type);
    }
    
    
    public static <T> T post(String path, Object body, Class<T> type, String token) throws IOException {
    	System.out.println("URL: " + BASE_URL + path);
        HttpURLConnection c = open(BASE_URL + path, "POST", token); 
        writeBody(c, body); 
        return parseResponse(c, type);
    }
    
    public static <T> T post(String path, Object body, TypeReference<T> type, String token) throws IOException {
    	System.out.println("URL: " + BASE_URL + path);
        HttpURLConnection c = open(BASE_URL + path, "POST", token); 
        writeBody(c, body); 
        return parseResponse(c, type);
    }
    
    public static <T> T put(String path, Object body, Class<T> type, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "PUT", token); 
        writeBody(c, body); 
        return parseResponse(c, type);
    }
    
    /*public static <T> T patch(String path, Object body, Class<T> type, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "PATCH", token);
        if (body != null) 
        	writeBody(c, body); 
        return parseResponse(c, type);
    }*/
    
    public static void delete(String path, String token) throws IOException {
        HttpURLConnection c = open(BASE_URL + path, "DELETE", token);
        int code = c.getResponseCode();
        if (code < 200 || code >= 300) 
        	throw new IOException("HTTP " + code);
    }

    private static void writeBody(HttpURLConnection c, Object body) throws IOException {
       // c.setDoOutput(true); 
       // c.setRequestProperty("Content-Type", "application/json");
        try (OutputStream os = c.getOutputStream()) { 
        	os.write(mapper.writeValueAsBytes(body)); 
        }
    }
    
    private static HttpURLConnection open(String url, String method, String token) throws IOException {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setRequestMethod(method); 
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("Content-Type", "application/json");
        c.setDoOutput(true); 
        c.setConnectTimeout(8000); 
        c.setReadTimeout(15000);
        if (token != null && !token.isEmpty()) 
        	c.setRequestProperty("Authorization", "Bearer " + token);
        return c;
    }
    
    private static <T> T parseResponse(HttpURLConnection c, TypeReference<T> t) throws IOException {
        int code = c.getResponseCode();
        
        if (code < 200 || code >= 300) {
            InputStream err = c.getErrorStream();
            String body = (err != null) ? new String(err.readAllBytes(), StandardCharsets.UTF_8) : "Greška na serveru";
            throw new IOException("HTTP " + code + ": " + body);
        }
        
        InputStream is = c.getInputStream();
        if (is == null) return null;
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        return mapper.readValue(body, t);
    }
    
    
    private static <T> T parseResponse(HttpURLConnection c, Class<T> t) throws IOException {
        int code = c.getResponseCode();
        
        if (code < 200 || code >= 300) {
            InputStream err = c.getErrorStream();
            String body = (err != null) ? new String(err.readAllBytes(), StandardCharsets.UTF_8) : "Greška na serveru";
            throw new IOException("HTTP " + code + ": " + body);
        }
        
        InputStream is = c.getInputStream();
        if (is == null) return null;
        String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        if (t == Void.class || body.isBlank()) return null;
        return mapper.readValue(body, t);
    }
    
    public static String encode(String val) { 
    	return URLEncoder.encode(val, StandardCharsets.UTF_8); 
    }
    
    public static ObjectMapper getMapper() { 
    	return mapper; 
    }
    
    
    public static String postMultipart(String path, String fieldName, InputStream inputStream, String fileName, String token) throws IOException {
    	byte[] bytes = inputStream.readAllBytes();

    	RequestBody fileBody = RequestBody.create(bytes, MediaType.parse("text/csv"));

    	RequestBody multipart = new MultipartBody.Builder()
    			.setType(MultipartBody.FORM)
    			.addFormDataPart(fieldName, fileName, fileBody)
    			.build();

    	Request req = new Request.Builder()
    			.url(BASE_URL + path)
    			.post(multipart)
    			.addHeader("Authorization", "Bearer " + token)
    			.build();

    	try (Response resp = client.newCall(req).execute()) {
    		assertSuccess(resp);
    		return resp.body().string();
    	}
    }
    
    
    private static void assertSuccess(Response resp) throws IOException {
        if (!resp.isSuccessful()) {
            String body = resp.body() != null ? resp.body().string() : "";
            throw new IOException("API greska " + resp.code() + ": " + body);
        }
    }
}
