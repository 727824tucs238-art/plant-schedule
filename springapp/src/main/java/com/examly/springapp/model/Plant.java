package com.examly.springapp.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

@Entity
public class Plant {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotBlank(message = "Plant name is required")
 private String plantName;

 @Min(value = 1, message = "Watering frequency must be at least 1 day")
 private int waterFrequencyDays;

 @Min(value = 0, message = "Sunlight hours cannot be negative")
 private int sunlightHoursRequired;

 @Min(value = 0, message = "Ideal temperature cannot be negative")
 private int idealTemperatureCelsius;

 public Plant() {
 }

 public Plant(String plantName, int waterFrequencyDays, int sunlightHoursRequired, int idealTemperatureCelsius) {
 this.plantName = plantName;
 this.waterFrequencyDays = waterFrequencyDays;
 this.sunlightHoursRequired = sunlightHoursRequired;
 this.idealTemperatureCelsius = idealTemperatureCelsius;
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

 public int getWaterFrequencyDays() {
 return waterFrequencyDays;
 }

 public void setWaterFrequencyDays(int waterFrequencyDays) {
 this.waterFrequencyDays = waterFrequencyDays;
 }

 public int getSunlightHoursRequired() {
 return sunlightHoursRequired;
 }

 public void setSunlightHoursRequired(int sunlightHoursRequired) {
 this.sunlightHoursRequired = sunlightHoursRequired;
 }

 public int getIdealTemperatureCelsius() {
 return idealTemperatureCelsius;
 }

 public void setIdealTemperatureCelsius(int idealTemperatureCelsius) {
 this.idealTemperatureCelsius = idealTemperatureCelsius;
 }
}

