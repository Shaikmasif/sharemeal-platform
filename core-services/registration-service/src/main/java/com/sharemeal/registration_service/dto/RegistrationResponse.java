package com.sharemeal.registration_service.dto;

import com.sharemeal.registration_service.enums.OrgType;
import com.sharemeal.registration_service.enums.Role;
import com.sharemeal.registration_service.enums.VerificationStatus;

public record RegistrationResponse(
        Long userId,
        Long organizationId,
        String email,
        Role role,
        String orgName,
        OrgType orgType,
        VerificationStatus verificationStatus
) {
}
