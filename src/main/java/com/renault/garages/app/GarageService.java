package com.renault.garages.app;

import com.renault.garages.domain.Garage;
import com.renault.garages.infra.repo.GarageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class GarageService {
	private final GarageRepository repo;

	public GarageService(GarageRepository repo) {
		this.repo = repo;
	}

	public Garage create(Garage g) {
		return repo.save(g);
	}

	public Garage update(UUID id, Garage payload) throws Exception {
		Garage g = get(id);
		g.setName(payload.getName());
		g.setAddress(payload.getAddress());
		g.setTelephone(payload.getTelephone());
		g.setEmail(payload.getEmail());
		g.setCity(payload.getCity());
		g.setCountry(payload.getCountry());
		g.setOpeningHours(payload.getOpeningHours());
		return repo.save(g);
	}

	public void delete(UUID id) {
		repo.deleteById(id);
	}

	public Garage get(UUID id) throws Exception {
		return repo.findById(id).orElseThrow(() -> new Exception("Garage not found"));
	}

	public Page<Garage> list(Pageable pageable) {
		return repo.findAll(pageable);
	}
}
