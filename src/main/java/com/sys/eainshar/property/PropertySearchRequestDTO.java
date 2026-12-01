package com.sys.eainshar.property;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PropertySearchRequestDTO(
        @NotNull(message = "Property type is required")
        Property.PropertyType propertyType,

        @NotNull(message = "Monthly rent is required")
        @Positive(message = "Rent must be greater than zero")
        BigDecimal monthlyRent,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "Township is required")
        String township
) {
}
