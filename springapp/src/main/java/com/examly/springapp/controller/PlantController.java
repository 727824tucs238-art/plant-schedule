package com.examly.springapp.controller;

import com.examly.springapp.model.Plant;
import com.examly.springapp.service.PlantService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/plants")
public class PlantController {

 private final PlantService plantService;

 @Autowired
 public PlantController(PlantService plantService) {
 this.plantService = plantService;
 }

 @GetMapping
 public ResponseEntity<List<Plant>> getAllPlants() {
 return ResponseEntity.ok(plantService.getAllPlants());
 }

 @GetMapping("/{id}")
 public ResponseEntity<Plant> getPlantById(@PathVariable Long id) {
 Optional<Plant> plant = plantService.getPlantById(id);
 return plant.map(ResponseEntity::ok)
 .orElseGet(() -> ResponseEntity.notFound().build());
 }

 @GetMapping("/plan")
 public ResponseEntity<List<Plant>> getCarePlan(@RequestParam(required = false) String method) {
 return ResponseEntity.ok(plantService.generateCarePlan(method));
 }

 @PostMapping
 public ResponseEntity<Plant> addPlant(@Valid @RequestBody Plant plant) {
 Plant saved = plantService.addPlant(plant);
 return ResponseEntity.status(HttpStatus.CREATED).body(saved);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Plant> updatePlant(@PathVariable Long id, @Valid @RequestBody Plant plant) {
 if (plantService.getPlantById(id).isEmpty()) {
 return ResponseEntity.notFound().build();
 }
 return ResponseEntity.ok(plantService.updatePlant(id, plant));
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> deletePlant(@PathVariable Long id) {
 Optional<Plant> plant = plantService.getPlantById(id);
 if (plant.isPresent()) {
 plantService.deletePlant(id);
 return ResponseEntity.noContent().build();
 }
 return ResponseEntity.notFound().build();
 }
}

