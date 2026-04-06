package com.renault.garages.api;

import com.renault.garages.domain.CarburantType;
import com.renault.garages.domain.Garage;
import com.renault.garages.infra.repo.GarageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/search/garages")
public class SearchController {
	private final GarageRepository repo;

	public SearchController(GarageRepository repo) {
		this.repo = repo;
	}

	@GetMapping("/by-carburant")
	public Page<Garage> byCarburant(@RequestParam CarburantType typeCarburant, Pageable pageable) {
		return repo.searchByCarburant(typeCarburant, pageable);
	}

}
