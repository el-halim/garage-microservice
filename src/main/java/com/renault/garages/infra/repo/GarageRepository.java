package com.renault.garages.infra.repo;

import com.renault.garages.domain.Garage;
import com.renault.garages.domain.CarburantType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.web.PageableDefault;

import java.util.UUID;

public interface GarageRepository extends JpaRepository<Garage, UUID> {
	Page<Garage> findByCity(String city, Pageable pageable);

	@Query("select distinct g from Garage g join g.vehicles v where v.typeCarburant = :carburant")
	Page<Garage> searchByCarburant(CarburantType carburant, Pageable pageable);
	
	Page<Garage> findAll(@PageableDefault(size = 50, page=0, sort="name") Pageable pageable);
}
