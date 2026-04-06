package com.renault.garages.app;

import com.renault.garages.domain.Accessory;
import com.renault.garages.domain.Vehicle;
import com.renault.garages.infra.repo.AccessoryRepository;
import com.renault.garages.infra.repo.VehicleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AccessoryService {
	private final AccessoryRepository repo;
	private final VehicleRepository vehicleRepo;

	public AccessoryService(AccessoryRepository repo, VehicleRepository vehicleRepo) {
		this.repo = repo;
		this.vehicleRepo = vehicleRepo;
	}

	public Accessory create(UUID vehicleId, Accessory a) throws Exception {
		Vehicle v = vehicleRepo.findById(vehicleId).orElseThrow(() -> new Exception("Vehicle not found"));
		a.setVehicle(v);
		return repo.save(a);
	}

	public Accessory update(UUID id, Accessory payload) throws Exception {
		Accessory a = repo.findById(id).orElseThrow(() -> new Exception("Accessory not found"));
		a.setName(payload.getName());
		a.setDescription(payload.getDescription());
		a.setPrice(payload.getPrice());
		a.setType(payload.getType());
		return repo.save(a);
	}

	public void delete(UUID id) {
		repo.deleteById(id);
	}

	public List<Accessory> listByVehicle(UUID vehicleId) {
		return repo.findByVehicleId(vehicleId);
	}
}
