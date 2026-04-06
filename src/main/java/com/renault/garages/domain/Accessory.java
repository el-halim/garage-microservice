package com.renault.garages.domain;

import org.hibernate.annotations.UuidGenerator;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accessory")
public class Accessory {
	@Id
	@UuidGenerator
	private java.util.UUID id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vehicle_id", nullable = false)
	private Vehicle vehicle;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private String description;
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal price;
	@Column(nullable = false)
	private String type;

	public java.util.UUID getId() {
		return id;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle v) {
		this.vehicle = v;
	}

	public String getName() {
		return name;
	}

	public void setName(String s) {
		this.name = s;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String s) {
		this.description = s;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal p) {
		this.price = p;
	}

	public String getType() {
		return type;
	}

	public void setType(String t) {
		this.type = t;
	}
}
