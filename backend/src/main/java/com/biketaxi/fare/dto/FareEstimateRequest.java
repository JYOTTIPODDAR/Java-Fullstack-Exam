package com.biketaxi.fare.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
public record FareEstimateRequest(@NotBlank String pickup, @NotBlank String destination,
                                  @NotNull @Positive @Max(500) Double distanceKm) {}
