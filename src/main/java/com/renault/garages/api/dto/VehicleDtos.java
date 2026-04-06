package com.renault.garages.api.dto;

import com.renault.garages.domain.CarburantType;
import jakarta.validation.constraints.*;

public class VehicleDtos {
	public record Create(@NotBlank String brand, @NotBlank String model, @NotNull Integer year,
			@NotNull CarburantType typeCarburant) {
	}

	public record Update(@NotBlank String brand, @NotBlank String model, @NotNull Integer year,
			@NotNull CarburantType typeCarburant) {
	}
}