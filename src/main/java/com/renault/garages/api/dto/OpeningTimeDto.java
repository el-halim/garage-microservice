package com.renault.garages.api.dto;

import jakarta.validation.constraints.*;
import java.time.LocalTime;

public record OpeningTimeDto(@NotNull LocalTime startTime, @NotNull LocalTime endTime) {
}