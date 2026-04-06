package com.renault.garages.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class AccessoryDtos {
	public record Create(@NotBlank String name, @NotBlank String description,
			@NotNull BigDecimal price, @NotBlank String type) {
	}

	public record Update(@NotBlank String name, @NotBlank String description,
			@NotNull BigDecimal price, @NotBlank String type) {
	}
}