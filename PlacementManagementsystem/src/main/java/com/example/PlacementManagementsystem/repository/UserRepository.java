package com.example.PlacementManagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PlacementManagementsystem.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

}
