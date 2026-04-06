package com.renault.garages.infra.events;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class VehicleCreatedConsumer {
	@KafkaListener(topics = "vehicle.created.v1", groupId = "garages-consumer")
	public void onVehicleCreated(VehicleCreatedEvent event) {
		System.out.println("Vehicle created event consumed: " + event);
	}
}
