package com.example.PlacementManagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PlacementManagementsystem.entity.AdminEntity;
import com.example.PlacementManagementsystem.repository.AdminRepository;

@Service
public class AdminService {

	@Autowired
	private AdminRepository ar;

	public AdminEntity registerAdmin(AdminEntity a) {
		return ar.save(a);
	}

	public List<AdminEntity> listAdminEntityData() {
		return ar.findAll();
	}

	public void deleteAdmin(int id) {
		ar.deleteById(id);
	}

}
