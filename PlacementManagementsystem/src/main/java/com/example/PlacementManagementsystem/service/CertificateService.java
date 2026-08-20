package com.example.PlacementManagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PlacementManagementsystem.entity.CertificateEntity;
import com.example.PlacementManagementsystem.repository.CertificateRepository;

@Service
public class CertificateService {

	@Autowired
	private CertificateRepository cr;

	public CertificateEntity registerCertificate(CertificateEntity c) {
		return cr.save(c);
	}

	public List<CertificateEntity> listCertificateEntityData() {
		return cr.findAll();
	}

	public void deleteCertificate(int id) {
		cr.deleteById(id);
	}

}
