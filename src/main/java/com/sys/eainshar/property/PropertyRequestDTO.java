package com.sys.eainshar.property;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record PropertyRequestDTO(
        @NotBlank(message = "Title is required")
        String title,

        String description,

        @NotNull(message = "Property type is required")
        Property.PropertyType propertyType,

        @NotNull(message = "Monthly rent is required")
        @Positive(message = "Rent must be greater than zero")
        BigDecimal monthlyRent,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "Township is required")
        String township,

        @NotBlank(message = "Address is required")
        String address,

        Integer availableRooms,
        List<String> amenities
) {
}
