package com.example.rapido.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class DriverProfileDTO {

    @NotBlank
    private String fullName;

    @Pattern(regexp = "^[0-9]{10}$")
    private String phone;

    @NotBlank
    private String vehicleNumber;

    private String vehicleModel;

    private String vehicleType;
}