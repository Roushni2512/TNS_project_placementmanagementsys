package com.example.PlacementManagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PlacementManagementsystem.entity.PlacementEntity;
import com.example.PlacementManagementsystem.repository.PlacementRepository;

@Service
public class PlacementService {

	@Autowired
	private PlacementRepository pr;

	public PlacementEntity registerPlacement(PlacementEntity p) {
		return pr.save(p);
	}

	public List<PlacementEntity> listPlacementEntityData() {
		return pr.findAll();
	}

	public void deletePlacement(int id) {
		pr.deleteById(id);
	}

}
