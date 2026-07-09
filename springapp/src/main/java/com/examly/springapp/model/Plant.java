package com.examly.springapp.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import java.time.LocalDate;

@Entity
@Table(name = "plants")
public class Plant {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotBlank(message = "Plant name is required")
 private String plantName;

 @NotNull(message = "Watering frequency is required")
 @Positive(message = "Watering frequency must be a positive number")
 private Integer wateringFrequency;

 private Integer sunlightHours;

 private Integer temperature;

 private LocalDate lastWatered;

 public Plant() {
 }

 public Plant(String plantName, Integer wateringFrequency, Integer sunlightHours, Integer temperature) {
 this.plantName = plantName;
 this.wateringFrequency = wateringFrequency;
 this.sunlightHours = sunlightHours;
 this.temperature = temperature;
 }

 public Plant(String plantName, Integer wateringFrequency, LocalDate lastWatered) {
 this.plantName = plantName;
 this.wateringFrequency = wateringFrequency;
 this.lastWatered = lastWatered;
 }

 public Long getId() {
 return id;
 }

 public void setId(Long id) {
 this.id = id;
 }

 public String getPlantName() {
 return plantName;
 }

 public void setPlantName(String plantName) {
 this.plantName = plantName;
 }

 public Integer getWateringFrequency() {
 return wateringFrequency;
 }

 public void setWateringFrequency(Integer wateringFrequency) {
 this.wateringFrequency = wateringFrequency;
 }

 public Integer getSunlightHours() {
 return sunlightHours;
 }

 public void setSunlightHours(Integer sunlightHours) {
 this.sunlightHours = sunlightHours;
 }

 public Integer getTemperature() {
 return temperature;
 }

 public void setTemperature(Integer temperature) {
 this.temperature = temperature;
 }

 public LocalDate getLastWatered() {
 return lastWatered;
 }

 public void setLastWatered(LocalDate lastWatered) {
 this.lastWatered = lastWatered;
 }
}

