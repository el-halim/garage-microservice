package com.renault.garages.infra.events;

import com.renault.garages.domain.CarburantType;
import java.util.UUID;

public record VehicleCreatedEvent(UUID id, UUID garageId, String brand, String model, Integer year,
		CarburantType typeCarburant) {
}