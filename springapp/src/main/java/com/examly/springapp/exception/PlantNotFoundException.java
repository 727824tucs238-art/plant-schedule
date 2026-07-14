package com.examly.springapp.exception;

public class PlantNotFoundException extends RuntimeException {

 public PlantNotFoundException(String message) {
 super(message);
 }
}

