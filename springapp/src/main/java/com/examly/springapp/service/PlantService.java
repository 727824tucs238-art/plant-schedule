package com.examly.springapp.service;

import com.examly.springapp.model.Plant;
import com.examly.springapp.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PlantService {

 @Autowired
 private PlantRepository plantRepository;

 public Plant addPlant(Plant plant) {
 return plantRepository.save(plant);
 }

 public List<Plant> getAllPlants() {
 return plantRepository.findAll();
 }

 public Optional<Plant> getPlantById(Long id) {
 return plantRepository.findById(id);
 }

 public Plant updatePlant(Long id, Plant updatedPlant) {
 Plant existingPlant = plantRepository.findById(id)
 .orElseThrow(() -> new RuntimeException("Plant not found with id: " + id));

 existingPlant.setPlantName(updatedPlant.getPlantName());
 existingPlant.setWateringFrequency(updatedPlant.getWateringFrequency());
 existingPlant.setLastWatered(updatedPlant.getLastWatered());
 existingPlant.setSunlightHours(updatedPlant.getSunlightHours());
 existingPlant.setTemperature(updatedPlant.getTemperature());

 return plantRepository.save(existingPlant);
 }

 public void deletePlant(Long id) {
 plantRepository.deleteById(id);
 }

 public List<Plant> generateCarePlan(String method) {
 List<Plant> plants = plantRepository.findAll();

 if (method == null) {
 return plants;
 }

 switch (method.toLowerCase()) {
 case "water":
 return plants.stream()
 .sorted((p1, p2) -> p1.getWateringFrequency().compareTo(p2.getWateringFrequency()))
 .collect(Collectors.toList());
 case "sunlight":
 return plants.stream()
 .sorted((p1, p2) -> {
 if (p1.getSunlightHours() == null && p2.getSunlightHours() == null)
 return 0;
 if (p1.getSunlightHours() == null)
 return 1;
 if (p2.getSunlightHours() == null)
 return -1;
 return p1.getSunlightHours().compareTo(p2.getSunlightHours());
 })
 .collect(Collectors.toList());
 default:
 return plants;
 }
 }
}

