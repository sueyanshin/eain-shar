package com.sys.eainshar.property;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PropertyResponseDTO(
        UUID id,
        String title,
        String description,
        Property.PropertyType propertyType,
        BigDecimal monthlyRent,
        String city,
        String address,
        Integer availableRooms,
        Boolean isAvailable,
        List<String> amenities,
        UUID landlordId,
        String landlordName,
        String landlordPhone,
        LocalDateTime createdAt
) {
}
