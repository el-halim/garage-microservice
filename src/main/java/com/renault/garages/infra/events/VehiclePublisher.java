package com.renault.garages.infra.events;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class VehiclePublisher {
	private final KafkaTemplate<String, VehicleCreatedEvent> kafka;

	public VehiclePublisher(KafkaTemplate<String, VehicleCreatedEvent> kafka) {
		this.kafka = kafka;
	}

	public void publish(VehicleCreatedEvent evt) {
		kafka.send("vehicle.created.v1", evt.id().toString(), evt);
	}
}
