package com.sharemeal.registration_service.mapper;

import com.sharemeal.registration_service.dto.OrganizationSummaryResponse;
import com.sharemeal.registration_service.entity.Organization;
import org.springframework.stereotype.Component;

@Component
public class OrganizationMapper {
    public OrganizationSummaryResponse buildResponse(Organization org){
        return new OrganizationSummaryResponse(org.getId(),
                org.getOrgName(),
                org.getOrgType(),
                org.getPhone(),
                org.getAddress(),
                org.getLocation().getY(),
                org.getLocation().getX(),
                org.getVerificationStatus());
    }
}
