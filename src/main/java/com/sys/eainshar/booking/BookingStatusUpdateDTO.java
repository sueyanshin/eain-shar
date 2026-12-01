package com.sys.eainshar.booking;

import jakarta.validation.constraints.NotNull;

public record BookingStatusUpdateDTO(
        @NotNull(message = "Status is required")
        BookingRequest.BookingStatus status
) {
}
