package com.sharemeal.registration_service.dto;

import com.sharemeal.registration_service.enums.VerificationStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull(message = "Verification status is required (APPROVED or REJECTED)")
        VerificationStatus status
) {}

