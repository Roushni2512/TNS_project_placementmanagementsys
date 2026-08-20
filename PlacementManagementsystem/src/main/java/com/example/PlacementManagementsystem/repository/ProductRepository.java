package com.example.PlacementManagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PlacementManagementsystem.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

}
