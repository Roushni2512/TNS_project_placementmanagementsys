package com.example.PlacementManagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PlacementManagementsystem.entity.ProductEntity;
import com.example.PlacementManagementsystem.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository pr;

	public ProductEntity registerProduct(ProductEntity p) {
		return pr.save(p);
	}

	public List<ProductEntity> listProductEntityData() {
		return pr.findAll();
	}

	public void deleteProduct(int id) {
		pr.deleteById(id);
	}

}
