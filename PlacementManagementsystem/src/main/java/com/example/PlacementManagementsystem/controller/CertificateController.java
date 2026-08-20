package com.example.PlacementManagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.PlacementManagementsystem.entity.CertificateEntity;
import com.example.PlacementManagementsystem.service.CertificateService;

@RestController
public class CertificateController {

	@Autowired
	private CertificateService cs;

	@PostMapping("/saveCertificate")
	public CertificateEntity saveCertificate(@RequestBody CertificateEntity c) {
		return cs.registerCertificate(c);
	}

	@GetMapping("/getAllCertificates")
	public List<CertificateEntity> getAllCertificates() {
		return cs.listCertificateEntityData();
	}

	@DeleteMapping("/deleteCertificate/{id}")
	public void deleteCertificate(@PathVariable int id) {
		cs.deleteCertificate(id);
	}

}
