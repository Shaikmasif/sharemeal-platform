package com.sharemeal.registration_service.controller;

import com.sharemeal.registration_service.dto.OrganizationSummaryResponse;
import com.sharemeal.registration_service.dto.UpdateStatusRequest;
import com.sharemeal.registration_service.entity.Organization;
import com.sharemeal.registration_service.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PatchMapping("/{id}/updateStatus")
    public ResponseEntity<OrganizationSummaryResponse> updateStatus(@PathVariable("id") Long orgId,@RequestBody UpdateStatusRequest updateStatusRequest){
     OrganizationSummaryResponse orgResponse = organizationService.updateVerificationStatus(orgId, updateStatusRequest.status());
     return ResponseEntity.ok(orgResponse);
    }

    @RequestMapping(path = "/ngo/nearby", method = RequestMethod.GET)
    public ResponseEntity<List<OrganizationSummaryResponse>> findNearByNgos(@RequestParam double lat,@RequestParam double lon,@RequestParam(defaultValue = "10.0") double radiusKm){
        List<OrganizationSummaryResponse> orgResponse = organizationService.findNearByNgos(lat, lon, radiusKm);
        return ResponseEntity.ok(orgResponse);
    }
}
