package com.deskapp.backend.desk.infrastructure.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandler {
	@ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleAllExceptions(Exception ex) {
       
        
        ex.printStackTrace(); 
        
        return ResponseEntity.status(500).body("Error interno: " + ex.getMessage());
    }
}
