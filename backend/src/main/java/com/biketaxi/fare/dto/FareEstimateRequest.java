package com.biketaxi.fare.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
public record FareEstimateRequest(@NotBlank String pickup,@NotBlank String destination,@Positive double distanceKm){}
