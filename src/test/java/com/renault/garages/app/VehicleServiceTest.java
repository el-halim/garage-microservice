package com.renault.garages.app;

import com.renault.garages.domain.CarburantType;
import com.renault.garages.domain.Garage;
import com.renault.garages.domain.Vehicle;
import com.renault.garages.infra.events.VehiclePublisher;
import com.renault.garages.infra.repo.GarageRepository;
import com.renault.garages.infra.repo.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VehicleServiceTest {
	@Test
	void shouldRejectWhenGarageIsFull() {
		GarageRepository garageRepo = mock(GarageRepository.class);
		VehicleRepository vehicleRepo = mock(VehicleRepository.class);
		VehiclePublisher publisher = mock(VehiclePublisher.class);
		UUID garageId = UUID.randomUUID();
		Garage g = new Garage();
		when(garageRepo.findById(garageId)).thenReturn(Optional.of(g));
		when(vehicleRepo.countByGarageId(garageId)).thenReturn(50L);
		VehicleService service = new VehicleService(garageRepo, vehicleRepo, publisher);
		Vehicle v = new Vehicle();
		v.setBrand("Renault");
		v.setModel("Megane");
		v.setYear(2021);
		v.setTypeCarburant(CarburantType.DIESEL);
		Exception ex = assertThrows(Exception.class, () -> service.create(garageId, v));
		assertTrue(ex.getMessage().contains("capacity"));
		verify(vehicleRepo, never()).save(Mockito.any());
		verifyNoInteractions(publisher);
	}
}
