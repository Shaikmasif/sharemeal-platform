package com.sharemeal.registration_service.dto;

import com.sharemeal.registration_service.enums.OrgType;
import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be atleast 8 characters")
        String password,

        @NotBlank(message = "Organization name is required")
        String orgName,

        @NotNull(message = "Organization type is required (RESTAURANT or NGO")
        OrgType orgType,

        @NotBlank(message = "Phone number is required")
        String phone,

        @NotBlank(message = "Address is required")
        String address,

        @NotNull(message = "Latitude is required")
        @DecimalMin("-90.0") @DecimalMax("90.0")
        Double latitude,

        @NotNull(message = "Longitude is required")
        @DecimalMin("-180.0") @DecimalMax("180.0")
        Double longitude
) {



}
