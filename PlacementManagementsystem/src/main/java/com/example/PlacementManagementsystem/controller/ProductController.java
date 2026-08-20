package com.example.PlacementManagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.PlacementManagementsystem.entity.ProductEntity;
import com.example.PlacementManagementsystem.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService ps;

	@PostMapping("/saveProduct")
	public ProductEntity saveProduct(@RequestBody ProductEntity p) {
		return ps.registerProduct(p);
	}

	@GetMapping("/getAllProducts")
	public List<ProductEntity> getAllProducts() {
		return ps.listProductEntityData();
	}

	@DeleteMapping("/deleteProduct/{id}")
	public void deleteProduct(@PathVariable int id) {
		ps.deleteProduct(id);
	}

}
