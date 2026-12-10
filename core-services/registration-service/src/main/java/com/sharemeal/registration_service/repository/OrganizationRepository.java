package com.sharemeal.registration_service.repository;

import com.sharemeal.registration_service.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
    Optional<Organization> findByUserId(Long id);
    @Query(value = """
                SELECT * FROM organizations o
                WHERE o.org_type = 'NGO'
                AND o.verification_status = 'APPROVED'
                AND ST_DWithin(o.location::geography, ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography, :radiusMeters)
            """, nativeQuery = true)
    List<Organization> findNearByApprovedNGOs(@Param("longitude") double longitude, @Param("latitude") double latitude, @Param("radiusMeters") double radiusMeters);
}
