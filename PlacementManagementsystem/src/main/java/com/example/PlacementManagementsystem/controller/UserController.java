package com.example.PlacementManagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.PlacementManagementsystem.entity.UserEntity;
import com.example.PlacementManagementsystem.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService us;

	@PostMapping("/saveUser")
	public UserEntity saveUser(@RequestBody UserEntity u) {
		return us.registerUser(u);
	}

	@GetMapping("/getAllUsers")
	public List<UserEntity> getAllUsers() {
		return us.listUserEntityData();
	}

	@DeleteMapping("/deleteUser/{id}")
	public void deleteUser(@PathVariable int id) {
		us.deleteUser(id);
	}

}
