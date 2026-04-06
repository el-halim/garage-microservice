package com.renault.garages.api.dto;

import jakarta.validation.constraints.*;
import java.time.DayOfWeek;
import java.util.*;

public class GarageDtos {
	public record Create(@NotBlank String name, @NotBlank String address, @NotBlank String telephone,
			@Email @NotBlank String email, @NotBlank String city, @NotBlank String country,
			@NotEmpty Map<DayOfWeek, java.util.List<OpeningTimeDto>> openingHours) {
	}

	public record Update(@NotBlank String name, @NotBlank String address, @NotBlank String telephone,
			@Email @NotBlank String email, @NotBlank String city, @NotBlank String country,
			@NotEmpty Map<DayOfWeek, java.util.List<OpeningTimeDto>> openingHours) {
	}
}
