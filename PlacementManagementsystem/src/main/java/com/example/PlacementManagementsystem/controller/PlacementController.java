package com.example.PlacementManagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.PlacementManagementsystem.entity.PlacementEntity;
import com.example.PlacementManagementsystem.service.PlacementService;

@RestController
public class PlacementController {

	@Autowired
	private PlacementService ps;

	@PostMapping("/savePlacement")
	public PlacementEntity savePlacement(@RequestBody PlacementEntity p) {
		return ps.registerPlacement(p);
	}

	@GetMapping("/getAllPlacements")
	public List<PlacementEntity> getAllPlacements() {
		return ps.listPlacementEntityData();
	}

	@DeleteMapping("/deletePlacement/{id}")
	public void deletePlacement(@PathVariable int id) {
		ps.deletePlacement(id);
	}

}
