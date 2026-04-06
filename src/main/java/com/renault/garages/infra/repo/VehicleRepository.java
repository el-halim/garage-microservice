package com.renault.garages.infra.repo;

import com.renault.garages.domain.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.UUID;

public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
	@Query("select v from Vehicle v where v.garage.id = :garageId")
	Page<Vehicle> findByGarageId(UUID garageId, Pageable pageable);

	@Query("select v from Vehicle v where v.model = :model")
	Page<Vehicle> findByModel(String model, Pageable pageable);

	long countByGarageId(UUID garageId);
}
