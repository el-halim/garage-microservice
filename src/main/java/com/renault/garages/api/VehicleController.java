package com.renault.garages.api;

import com.renault.garages.api.dto.VehicleDtos;
import com.renault.garages.domain.Vehicle;
import com.renault.garages.app.VehicleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class VehicleController {
	private final VehicleService service;

	public VehicleController(VehicleService service) {
		this.service = service;
	}

	@PostMapping("/garages/{garageId}/vehicles")
	public Vehicle create(@PathVariable UUID garageId, @Valid @RequestBody VehicleDtos.Create dto) throws Exception {
		Vehicle v = new Vehicle();
		v.setBrand(dto.brand());
		v.setModel(dto.model());
		v.setYear(dto.year());
		v.setTypeCarburant(dto.typeCarburant());
		return service.create(garageId, v);
	}

	@PutMapping("/vehicles/{id}")
	public Vehicle update(@PathVariable UUID id, @Valid @RequestBody VehicleDtos.Update dto) throws Exception {
		Vehicle v = new Vehicle();
		v.setBrand(dto.brand());
		v.setModel(dto.model());
		v.setYear(dto.year());
		v.setTypeCarburant(dto.typeCarburant());
		return service.update(id, v);
	}

	@DeleteMapping("/vehicles/{id}")
	public void delete(@PathVariable UUID id) {
		service.delete(id);
	}

	@GetMapping("/garages/{garageId}/vehicles")
	public Page<Vehicle> listByGarage(@PathVariable UUID garageId, Pageable pageable) {
		return service.listByGarage(garageId, pageable);
	}

	@GetMapping("/vehicles")
	public Page<Vehicle> listByModel(@RequestParam String model, Pageable pageable) {
		return service.listByModel(model, pageable);
	}
}
