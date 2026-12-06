package com.deskapp.backend.shared.infrastructure.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.deskapp.backend.shared.domain.exception.BusinessException;
import com.deskapp.backend.shared.domain.exception.ConflictException;
import com.deskapp.backend.shared.domain.exception.NotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
	// 🔴 404
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException ex) {
        return ResponseEntity
                .status(404)
                .body(Map.of("error", ex.getMessage()));
    }

    // 🟠 409
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<Map<String, String>> handleConflict(ConflictException ex) {
        return ResponseEntity
                .status(409)
                .body(Map.of("error", ex.getMessage()));
    }

    // 🟡 400
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, String>> handleBusiness(BusinessException ex) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("error", ex.getMessage()));
    }
    
    // 🔵 500 
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleUnexpected(Exception ex) {

        return ResponseEntity
                .status(500)
                .body(Map.of(
                        "error", "Unexpected internal server error"
                ));
    }

    
}
