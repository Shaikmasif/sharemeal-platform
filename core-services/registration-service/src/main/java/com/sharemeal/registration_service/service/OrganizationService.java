package com.sharemeal.registration_service.service;

import com.sharemeal.registration_service.dto.OrganizationSummaryResponse;
import com.sharemeal.registration_service.enums.VerificationStatus;

import java.util.List;

public interface OrganizationService {
    public OrganizationSummaryResponse updateVerificationStatus(Long orgId, VerificationStatus verificationStatus);
    public List<OrganizationSummaryResponse> findNearByNgos(double lat, double lon, double radiusKm);
}
