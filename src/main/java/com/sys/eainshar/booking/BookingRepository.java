package com.sys.eainshar.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<BookingRequest, UUID> {
    List<BookingRequest> findByTenantIdOrderByCreatedAtDesc(UUID tenantId);

    List<BookingRequest> findByPropertyLandlordIdOrderByCreatedAtDesc(UUID landlord);

    boolean existsByTenantIdAndPropertyIdAndStatus(UUID propertyId, UUID tenantId, BookingRequest.BookingStatus status);
}
