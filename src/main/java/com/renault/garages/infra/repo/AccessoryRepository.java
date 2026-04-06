package com.renault.garages.infra.repo;

import com.renault.garages.domain.Accessory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AccessoryRepository extends JpaRepository<Accessory, UUID> {
	List<Accessory> findByVehicleId(UUID vehicleId);
}
