package com.sys.eainshar.booking;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record BookingResponseDTO(
        UUID id,
        UUID propertyId,
        String propertyTitle,
        UUID tenantId,
        String tenantName,
        String tenantPhone,
        LocalDate moveInDate,
        String message,
        BookingRequest.BookingStatus status,
        LocalDateTime createdAt
) {

}
