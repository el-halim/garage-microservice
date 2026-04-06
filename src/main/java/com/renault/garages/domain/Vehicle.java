package com.renault.garages.domain;

import org.hibernate.annotations.UuidGenerator;
import jakarta.persistence.*;

@Entity
@Table(name = "vehicle")
public class Vehicle {
	@Id
	@UuidGenerator
	private java.util.UUID id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "garage_id", nullable = false)
	private Garage garage;
	@Column(nullable = false)
	private String brand;
	@Column(nullable = false)
	private String model;
	@Column(nullable = false)
	private Integer year;
	@Enumerated(EnumType.STRING)
	@Column(name = "type_carburant", nullable = false)
	private CarburantType typeCarburant;
	@OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
	private java.util.List<Accessory> accessories = new java.util.ArrayList<>();

	public java.util.UUID getId() {
		return id;
	}

	public Garage getGarage() {
		return garage;
	}

	public void setGarage(Garage g) {
		this.garage = g;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String s) {
		this.brand = s;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String s) {
		this.model = s;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer y) {
		this.year = y;
	}

	public CarburantType getTypeCarburant() {
		return typeCarburant;
	}

	public void setTypeCarburant(CarburantType t) {
		this.typeCarburant = t;
	}

	public java.util.List<Accessory> getAccessories() {
		return accessories;
	}
}
