package com.sys.eainshar.booking;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO request) {
        return ResponseEntity.ok(bookingService.createBooking(request));
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingResponseDTO>> getTenantBookings() {
        return ResponseEntity.ok(bookingService.getMyBookings());
    }

    @GetMapping("/landlord")
    public ResponseEntity<List<BookingResponseDTO>> getLandLordBookings() {
        return ResponseEntity.ok(bookingService.getLandLordBookings());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookingResponseDTO> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody BookingStatusUpdateDTO request
    ) {
        return ResponseEntity.ok(bookingService.updateBookingStatus(id, request.status()));
    }


}
