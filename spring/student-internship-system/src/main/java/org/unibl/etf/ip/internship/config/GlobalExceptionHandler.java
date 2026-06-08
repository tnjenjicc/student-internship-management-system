package org.unibl.etf.ip.internship.config;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
        String message = ex.getMessage();
        HttpStatus status = resolveStatus(message);
        return ResponseEntity.status(status).body(Map.of("message", message != null ? message : "Doslo je do greske."));
    }

    private HttpStatus resolveStatus(String message) {
        if (message == null) return HttpStatus.BAD_REQUEST;

        String lower = message.toLowerCase();

        //409 
        if (lower.contains("vec prijavljen") || lower.contains("postoji")) {
            return HttpStatus.CONFLICT; 
        }

        //404
        if (lower.contains("nije pronadjen") || lower.contains("not found")) {
            return HttpStatus.NOT_FOUND; 
        }

        //400 
        return HttpStatus.BAD_REQUEST;
    }
}
