package com.sys.eainshar.booking;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record BookingRequestDTO(
        @NotNull(message = "Property ID is required")
        UUID propertyId,

        @NotNull(message = "Move-in date is required")
        @FutureOrPresent(message = "Move-in date cannot be in the past")
        LocalDate moveInDate,

        String message

) {
}
