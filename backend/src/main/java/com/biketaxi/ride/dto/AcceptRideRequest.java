package com.biketaxi.ride.dto;
import jakarta.validation.constraints.NotNull;
public record AcceptRideRequest(@NotNull Long captainId) {}
