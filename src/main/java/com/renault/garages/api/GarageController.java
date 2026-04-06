package com.renault.garages.api;

import com.renault.garages.api.dto.GarageDtos;
import com.renault.garages.domain.Garage;
import com.renault.garages.domain.OpeningTime;
import com.renault.garages.app.GarageService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/garages")
public class GarageController {
	private final GarageService service;

	public GarageController(GarageService service) {
		this.service = service;
	}

	@PostMapping
	public Garage create(@Valid @RequestBody GarageDtos.Create dto) {
		Garage g = new Garage();
		g.setName(dto.name());
		g.setAddress(dto.address());
		g.setTelephone(dto.telephone());
		g.setEmail(dto.email());
		g.setCity(dto.city());
		g.setCountry(dto.country());
		
//		for (Map.Entry<DayOfWeek, List<OpeningTimeDto>> entry : dto.openingHours().entrySet()) {
//			List<OpeningTimeDto> lstOpeningDto = entry.getValue();
//			List<OpeningTime> lstOpeningTime = new ArrayList<>();
//			for (OpeningTimeDto objet : lstOpeningDto) {
//				OpeningTime opening = new OpeningTime();
//				opening.setStartTime(objet.startTime());
//				opening.setEndTime(objet.endTime());
//				lstOpeningTime.add(opening);
//			}
//
//			mapOpeningHours.put(entry.getKey(), lstOpeningTime);
//
//		}

		Map<DayOfWeek, List<OpeningTime>> mapOpeningHours = dto.openingHours().entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream()
						.map(obj -> new OpeningTime(obj.startTime(), obj.endTime())).toList()));

		g.setOpeningHours(mapOpeningHours);
		return service.create(g);
	}

	@PutMapping("/{id}")
	public Garage update(@PathVariable UUID id, @Valid @RequestBody GarageDtos.Update dto) throws Exception {
		Garage g = new Garage();
		g.setName(dto.name());
		g.setAddress(dto.address());
		g.setTelephone(dto.telephone());
		g.setEmail(dto.email());
		g.setCity(dto.city());
		g.setCountry(dto.country());

		
//		for (Map.Entry<DayOfWeek, List<OpeningTimeDto>> entry : dto.openingHours().entrySet()) {
//		List<OpeningTimeDto> lstOpeningDto = entry.getValue();
//		List<OpeningTime> lstOpeningTime = new ArrayList<>();
//		for (OpeningTimeDto objet : lstOpeningDto) {
//			OpeningTime opening = new OpeningTime();
//			opening.setStartTime(objet.startTime());
//			opening.setEndTime(objet.endTime());
//			lstOpeningTime.add(opening);
//		}
//
//		mapOpeningHours.put(entry.getKey(), lstOpeningTime);
//
//	}
		
		Map<DayOfWeek, List<OpeningTime>> mapOpeningHours = dto.openingHours().entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream()
						.map(obj -> new OpeningTime(obj.startTime(), obj.endTime())).toList()));

		g.setOpeningHours(mapOpeningHours);
		return service.update(id, g);
	}

	@GetMapping("/{id}")
	public Garage get(@PathVariable UUID id) throws Exception {
		return service.get(id);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable UUID id) {
		service.delete(id);
	}

	@GetMapping
	public Page<Garage> list(Pageable pageable) {
		return service.list(pageable);
	}
}
