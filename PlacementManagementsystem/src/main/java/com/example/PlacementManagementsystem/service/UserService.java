package com.example.PlacementManagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PlacementManagementsystem.entity.UserEntity;
import com.example.PlacementManagementsystem.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository ur;

	public UserEntity registerUser(UserEntity u) {
		return ur.save(u);
	}

	public List<UserEntity> listUserEntityData() {
		return ur.findAll();
	}

	public void deleteUser(int id) {
		ur.deleteById(id);
	}

}
