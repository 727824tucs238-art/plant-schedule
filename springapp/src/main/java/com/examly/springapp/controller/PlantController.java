package com.examly.springapp.controller;

import com.examly.springapp.model.Plant;
import com.examly.springapp.service.PlantService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
public class PlantController {

 @Autowired
 private PlantService plantService;

 @PostMapping
 public ResponseEntity<Plant> addPlant(@Valid @RequestBody Plant plant) {
 return ResponseEntity.ok(plantService.addPlant(plant));
 }

 @GetMapping
 public ResponseEntity<List<Plant>> getAllPlants() {
 return ResponseEntity.ok(plantService.getAllPlants());
 }

 @GetMapping("/plan")
 public ResponseEntity<List<Plant>> getCarePlan(@RequestParam(required = false) String method) {
 return ResponseEntity.ok(plantService.generateCarePlan(method));
 }

 @PutMapping("/{id}")
 public ResponseEntity<Plant> updatePlant(@PathVariable Long id, @Valid @RequestBody Plant plant) {
 return ResponseEntity.ok(plantService.updatePlant(id, plant));
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> deletePlant(@PathVariable Long id) {
 if (!plantService.getPlantById(id).isPresent()) {
 return ResponseEntity.notFound().build();
 }
 plantService.deletePlant(id);
 return ResponseEntity.noContent().build();
 }
}

