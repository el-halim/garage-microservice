package com.renault.garages.domain;

import org.hibernate.annotations.UuidGenerator;
import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.util.*;

@Entity
@Table(name = "garage")
public class Garage {
	@Id
	@UuidGenerator
	private java.util.UUID id;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String address;
	@Column(nullable = false)
	private String telephone;
	@Column(nullable = false)
	private String email;
	@Column(nullable = false)
	private String city;
	@Column(nullable = false)
	private String country;
	@Column(name = "horaires_ouverture", columnDefinition = "jsonb", nullable = false)
	private Map<DayOfWeek, java.util.List<OpeningTime>> openingHours = new EnumMap<>(DayOfWeek.class);
	@OneToMany(mappedBy = "garage", cascade = CascadeType.ALL)
	private java.util.List<Vehicle> vehicles = new java.util.ArrayList<>();

	public java.util.UUID getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String s) {
		this.name = s;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String s) {
		this.address = s;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String s) {
		this.telephone = s;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String s) {
		this.email = s;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String s) {
		this.city = s;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String s) {
		this.country = s;
	}

	public Map<DayOfWeek, java.util.List<OpeningTime>> getOpeningHours() {
		return openingHours;
	}

	public void setOpeningHours(Map<DayOfWeek, java.util.List<OpeningTime>> m) {
		this.openingHours = m;
	}

	public java.util.List<Vehicle> getVehicles() {
		return vehicles;
	}
}
