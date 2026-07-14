package com.examly.springapp.service;

import com.examly.springapp.model.Plant;

import java.util.List;
import java.util.Optional;

public interface PlantService {

 List<Plant> getAllPlants();

 Plant addPlant(Plant plant);

 Optional<Plant> getPlantById(Long id);

 Plant updatePlant(Long id, Plant plant);

 void deletePlant(Long id);

 List<Plant> generateCarePlan(String method);
}

