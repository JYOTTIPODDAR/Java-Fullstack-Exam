package com.biketaxi.captain.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
public record CaptainRegistrationRequest(@NotBlank String fullName,@Email @NotBlank String email,
 String phone,@NotBlank String vehicleNumber,@NotBlank String licenseNumber){}
