package com.example.busbooking.controller;

import com.example.busbooking.service.BookingNotFoundException;
import com.example.busbooking.service.DuplicateSeatException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(BookingNotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(BookingNotFoundException ex) { return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message",ex.getMessage())); }
    @ExceptionHandler(DuplicateSeatException.class)
    public ResponseEntity<Map<String,Object>> duplicate(DuplicateSeatException ex) { return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message",ex.getMessage())); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException ex) {
        String msg=ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Validation failed.");
        return ResponseEntity.badRequest().body(Map.of("message",msg));
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> badRequest(IllegalArgumentException ex) { return ResponseEntity.badRequest().body(Map.of("message",ex.getMessage()==null?"Invalid request":ex.getMessage())); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> general(Exception ex) { log.error("Unhandled bus-booking API error",ex); return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message","Unexpected server error. Check the Spring Boot console for the detailed cause.")); }
}
