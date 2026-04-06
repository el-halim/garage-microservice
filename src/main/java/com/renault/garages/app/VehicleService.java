package com.renault.garages.app;

import com.renault.garages.domain.Garage;
import com.renault.garages.domain.Vehicle;
import com.renault.garages.infra.events.VehicleCreatedEvent;
import com.renault.garages.infra.events.VehiclePublisher;
import com.renault.garages.infra.repo.GarageRepository;
import com.renault.garages.infra.repo.VehicleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class VehicleService {
	private static final int MAX_VEHICLES_PER_GARAGE = 50;
	private final GarageRepository garageRepo;
	private final VehicleRepository vehicleRepo;
	private final VehiclePublisher publisher;

	public VehicleService(GarageRepository garageRepo, VehicleRepository vehicleRepo, VehiclePublisher publisher) {
		this.garageRepo = garageRepo;
		this.vehicleRepo = vehicleRepo;
		this.publisher = publisher;
	}

	@Transactional
	public Vehicle create(UUID garageId, Vehicle v) throws Exception {
		Garage g = garageRepo.findById(garageId).orElseThrow(() -> new Exception("Garage not found"));
		long current = vehicleRepo.countByGarageId(garageId);
		if (current >= MAX_VEHICLES_PER_GARAGE)
			throw new Exception("Garage capacity exceeded (50 vehicles max)");
		v.setGarage(g);
		Vehicle saved = vehicleRepo.save(v);
		publisher.publish(new VehicleCreatedEvent(saved.getId(), g.getId(), saved.getBrand(), saved.getModel(),
				saved.getYear(), saved.getTypeCarburant()));
		return saved;
	}

	public Vehicle update(UUID id, Vehicle payload) throws Exception {
		Vehicle v = vehicleRepo.findById(id).orElseThrow(() -> new Exception("Vehicle not found"));
		v.setBrand(payload.getBrand());
		v.setModel(payload.getModel());
		v.setYear(payload.getYear());
		v.setTypeCarburant(payload.getTypeCarburant());
		return vehicleRepo.save(v);
	}

	public void delete(UUID id) {
		vehicleRepo.deleteById(id);
	}

	public Page<Vehicle> listByGarage(UUID garageId, Pageable pageable) {
		return vehicleRepo.findByGarageId(garageId, pageable);
	}

	public Page<Vehicle> listByModel(String model, Pageable pageable) {
		return vehicleRepo.findByModel(model, pageable);
	}
}
