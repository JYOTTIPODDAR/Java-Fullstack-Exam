package com.biketaxi.fare.dto;
import java.math.BigDecimal;
public record FareEstimateResponse(double distanceKm,BigDecimal baseFare,BigDecimal surgeMultiplier,BigDecimal estimatedFare){}
