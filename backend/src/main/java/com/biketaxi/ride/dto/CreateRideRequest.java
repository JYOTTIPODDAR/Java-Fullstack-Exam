package com.biketaxi.ride.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Max;
public record CreateRideRequest(@NotNull Long riderId, @NotBlank String pickup,
 @NotBlank String destination, @NotNull @Positive @Max(500) Double distanceKm) {}
