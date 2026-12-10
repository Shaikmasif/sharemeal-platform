package com.sharemeal.registration_service.dto;

import com.sharemeal.registration_service.enums.OrgType;
import com.sharemeal.registration_service.enums.VerificationStatus;

import java.util.UUID;

public record OrganizationSummaryResponse(
        Long id,
        String orgName,
        OrgType orgType,
        String phone,
        String address,
        double latitude,
        double longitude,
        VerificationStatus verificationStatus
) {

}
