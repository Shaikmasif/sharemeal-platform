package com.sharemeal.registration_service.service;

import com.sharemeal.registration_service.dto.RegisterRequest;
import com.sharemeal.registration_service.dto.RegistrationResponse;
import com.sharemeal.registration_service.entity.Organization;
import com.sharemeal.registration_service.entity.User;
import com.sharemeal.registration_service.enums.OrgType;
import com.sharemeal.registration_service.enums.Role;
import com.sharemeal.registration_service.enums.VerificationStatus;
import com.sharemeal.registration_service.repository.OrganizationRepository;
import com.sharemeal.registration_service.repository.UserRepository;
import com.sharemeal.registration_service.util.SpatialPointFactory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserRepository userRepo;
    private final OrganizationRepository organiztionRepo;
    private final PasswordEncoder passwordEncoder;

    private final SpatialPointFactory spatialPointFactory;

    private final GeometryFactory geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);

    @Transactional
    public RegistrationResponse register(RegisterRequest request){
            if(userRepo.existsByEmail(request.email())){
                throw new IllegalArgumentException("Email is already registered : " + request.email());
            }

            Role role = (request.orgType() == OrgType.RESTAURANT)
                    ? Role.ROLE_RESTAURANT
                    : Role.ROLE_NGO;

        User user = User.builder()
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(role)
                .isActive(true)
                .build();

        User savedUser = userRepo.save(user);

        //Point location = geometryFactory.createPoint(new Coordinate(request.longitude(), request.latitude()));

        Point location = spatialPointFactory.createPoint(request.longitude(), request.latitude());

        Organization org = Organization.builder()
                .user(savedUser)
                .orgName(request.orgName())
                .orgType(request.orgType())
                .phone(request.phone())
                .address(request.address())
                .verificationStatus(VerificationStatus.PENDING)
                .location(location)
                .build();

        Organization savedOrganization = organiztionRepo.save(org);

        return new RegistrationResponse(
                savedUser.getId(),
                savedOrganization.getId(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedOrganization.getOrgName(),
                savedOrganization.getOrgType(),
                savedOrganization.getVerificationStatus()
        );
    }
}
