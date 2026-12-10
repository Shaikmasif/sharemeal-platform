package com.sharemeal.registration_service.service;

import com.sharemeal.registration_service.dto.OrganizationSummaryResponse;
import com.sharemeal.registration_service.entity.Organization;
import com.sharemeal.registration_service.enums.VerificationStatus;
import com.sharemeal.registration_service.mapper.OrganizationMapper;
import com.sharemeal.registration_service.repository.OrganizationRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepo;
    private final OrganizationMapper organizationMapper;

    public OrganizationSummaryResponse updateVerificationStatus(Long orgId, VerificationStatus verificationStatus){
        Organization org = organizationRepo.findById(orgId).orElseThrow(() -> new EntityNotFoundException("Organization not found with id : " + orgId));
        org.setVerificationStatus(verificationStatus);

        Organization savedOrg = organizationRepo.save(org);
        return organizationMapper.buildResponse(savedOrg);
    }

    @Transactional
    public List<OrganizationSummaryResponse> findNearByNgos(double lat, double lon, double radiusKm){
        double radiusMeter = radiusKm * 1000.0;
        return organizationRepo.findNearByApprovedNGOs(lon, lat, radiusMeter)
                .stream()
                .map(organizationMapper::buildResponse)
                .toList();
    }

}
