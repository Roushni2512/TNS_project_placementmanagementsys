package com.example.PlacementManagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.PlacementManagementsystem.entity.AdminEntity;
import com.example.PlacementManagementsystem.service.AdminService;

@RestController
public class AdminController {

	@Autowired
	private AdminService as;

	@PostMapping("/saveAdmin")
	public AdminEntity saveAdmin(@RequestBody AdminEntity a) {
		return as.registerAdmin(a);
	}

	@GetMapping("/getAllAdmins")
	public List<AdminEntity> getAllAdmins() {
		return as.listAdminEntityData();
	}

	@DeleteMapping("/deleteAdmin/{id}")
	public void deleteAdmin(@PathVariable int id) {
		as.deleteAdmin(id);
	}

}
