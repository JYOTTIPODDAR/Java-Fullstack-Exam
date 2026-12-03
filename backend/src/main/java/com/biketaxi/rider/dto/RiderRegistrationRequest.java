package com.biketaxi.rider.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
public record RiderRegistrationRequest(@NotBlank String fullName,@Email @NotBlank String email,String phone){}
