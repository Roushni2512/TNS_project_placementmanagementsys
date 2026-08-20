package com.example.PlacementManagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "placement_entity")
public class PlacementEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String studentName;
	private String companyName;
	private String packageOffered;
	private String placementDate;

	public PlacementEntity() {
	}

	public PlacementEntity(Integer id, String studentName, String companyName, String packageOffered,
			String placementDate) {
		this.id = id;
		this.studentName = studentName;
		this.companyName = companyName;
		this.packageOffered = packageOffered;
		this.placementDate = placementDate;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getPackageOffered() {
		return packageOffered;
	}

	public void setPackageOffered(String packageOffered) {
		this.packageOffered = packageOffered;
	}

	public String getPlacementDate() {
		return placementDate;
	}

	public void setPlacementDate(String placementDate) {
		this.placementDate = placementDate;
	}

}
