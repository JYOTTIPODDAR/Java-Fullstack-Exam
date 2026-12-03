package com.biketaxi.ride.dto;
import jakarta.validation.constraints.NotBlank;
public record OtpRequest(@NotBlank String otp) {}
