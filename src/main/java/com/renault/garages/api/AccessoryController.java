package com.renault.garages.api;

import com.renault.garages.api.dto.AccessoryDtos;
import com.renault.garages.domain.Accessory;
import com.renault.garages.app.AccessoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AccessoryController {
	private final AccessoryService service;

	public AccessoryController(AccessoryService service) {
		this.service = service;
	}

	@PostMapping("/vehicles/{vehicleId}/accessories")
	public Accessory create(@PathVariable UUID vehicleId, @Valid @RequestBody AccessoryDtos.Create dto) throws Exception {
		Accessory a = new Accessory();
		a.setName(dto.name());
		a.setDescription(dto.description());
		a.setPrice(dto.price());
		a.setType(dto.type());
		return service.create(vehicleId, a);
	}

	@PutMapping("/accessories/{id}")
	public Accessory update(@PathVariable UUID id, @Valid @RequestBody AccessoryDtos.Update dto) throws Exception {
		Accessory a = new Accessory();
		a.setName(dto.name());
		a.setDescription(dto.description());
		a.setPrice(dto.price());
		a.setType(dto.type());
		return service.update(id, a);
	}

	@DeleteMapping("/accessories/{id}")
	public void delete(@PathVariable UUID id) {
		service.delete(id);
	}

	@GetMapping("/vehicles/{vehicleId}/accessories")
	public List<Accessory> list(@PathVariable UUID vehicleId) {
		return service.listByVehicle(vehicleId);
	}
}
