package com.examly.springapp.service;

import com.examly.springapp.exception.PlantNotFoundException;
import com.examly.springapp.model.Plant;
import com.examly.springapp.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class PlantServiceImpl implements PlantService {

 private final PlantRepository plantRepository;

 @Autowired
 public PlantServiceImpl(PlantRepository plantRepository) {
 this.plantRepository = plantRepository;
 }

 @Override
 public List<Plant> getAllPlants() {
 return plantRepository.findAll();
 }

 @Override
 public Plant addPlant(Plant plant) {
 return plantRepository.save(plant);
 }

 @Override
 public Optional<Plant> getPlantById(Long id) {
 return plantRepository.findById(id);
 }

 @Override
 public Plant updatePlant(Long id, Plant plant) {
 Plant existing = plantRepository.findById(id)
 .orElseThrow(() -> new PlantNotFoundException("Plant not found with id: " + id));

 existing.setPlantName(plant.getPlantName());
 existing.setWaterFrequencyDays(plant.getWaterFrequencyDays());
 existing.setSunlightHoursRequired(plant.getSunlightHoursRequired());
 existing.setIdealTemperatureCelsius(plant.getIdealTemperatureCelsius());

 return plantRepository.save(existing);
 }

 @Override
 public void deletePlant(Long id) {
 plantRepository.deleteById(id);
 }


 @Override
 public List<Plant> generateCarePlan(String method) {
 List<Plant> plants = plantRepository.findAll();

 if (method == null) {
 return plants;
 }

 if ("water".equalsIgnoreCase(method)) {
 plants.sort(Comparator.comparingInt(Plant::getWaterFrequencyDays));
 } else if ("sunlight".equalsIgnoreCase(method)) {
 plants.sort(Comparator.comparingInt(Plant::getSunlightHoursRequired).reversed());
 }

 return plants;
 }
}

