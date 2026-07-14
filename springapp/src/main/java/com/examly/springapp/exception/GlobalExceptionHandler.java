package com.examly.springapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(PlantNotFoundException.class)
 public ResponseEntity<Map<String, Object>> handlePlantNotFound(PlantNotFoundException ex) {
 return buildResponse(HttpStatus.NOT_FOUND, "PLANT_NOT_FOUND", ex.getMessage());
 }

 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
 Map<String, String> fieldErrors = new HashMap<>();
 ex.getBindingResult().getFieldErrors()
 .forEach(fieldError -> fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage()));

 Map<String, Object> body = new HashMap<>();
 body.put("timestamp", LocalDateTime.now());
 body.put("status", HttpStatus.BAD_REQUEST.value());
 body.put("error", "VALIDATION_FAILED");
 body.put("fieldErrors", fieldErrors);
 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
 }

 private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String error, String message) {
 Map<String, Object> body = new HashMap<>();
 body.put("timestamp", LocalDateTime.now());
 body.put("status", status.value());
 body.put("error", error);
 body.put("message", message);
 return ResponseEntity.status(status).body(body);
 }
}

