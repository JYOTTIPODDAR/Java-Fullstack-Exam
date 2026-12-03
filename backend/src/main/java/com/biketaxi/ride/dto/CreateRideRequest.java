package com.biketaxi.ride.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public record CreateRideRequest(@NotNull Long riderId, @NotBlank String pickup,
 @NotBlank String destination, Double distanceKm) {}
