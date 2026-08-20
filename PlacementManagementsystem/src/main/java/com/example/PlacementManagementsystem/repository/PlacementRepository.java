package com.example.PlacementManagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PlacementManagementsystem.entity.PlacementEntity;

public interface PlacementRepository extends JpaRepository<PlacementEntity, Integer> {

}
