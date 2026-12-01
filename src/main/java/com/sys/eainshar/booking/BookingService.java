package com.sys.eainshar.booking;

import com.sys.eainshar.exception.ResourceNotFoundException;
import com.sys.eainshar.exception.UnauthorizedActionException;
import com.sys.eainshar.property.Property;
import com.sys.eainshar.property.PropertyRepository;
import com.sys.eainshar.user.User;
import com.sys.eainshar.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Book;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() ->
                new ResourceNotFoundException("Authenticated user not found"));
    }

    public BookingResponseDTO createBooking(BookingRequestDTO request) {
        User tenant = getCurrentUser();

        Property property = propertyRepository.findById(request.propertyId()).orElseThrow(() ->
                new ResourceNotFoundException("Property not found"));

        if (!property.getIsAvailable() || (property.getAvailableRooms() != null && property.getAvailableRooms() <= 0)) {
            throw new IllegalStateException("This property has not available room");
        }

        if (bookingRepository.existsByTenantIdAndPropertyIdAndStatus(request.propertyId(), tenant.getId(), BookingRequest.BookingStatus.PENDING)) {
            throw new IllegalStateException("You already have a pending request for this property");
        }

        BookingRequest booking = new BookingRequest();
        booking.setTenant(tenant);
        booking.setProperty(property);
        booking.setMessage(request.message());
        booking.setMoveInDate(request.moveInDate());

        return mapToResponse(bookingRepository.save(booking));
    }

    public List<BookingResponseDTO> getMyBookings() {
        User tenant = getCurrentUser();

        return bookingRepository.findByTenantIdOrderByCreatedAtDesc(tenant.getId())
                .stream().map(this::mapToResponse).toList();
    }

    public List<BookingResponseDTO> getLandLordBookings() {
        User landlord = getCurrentUser();
        return bookingRepository.findByPropertyLandlordIdOrderByCreatedAtDesc(landlord.getId())
                .stream().map(this::mapToResponse).toList();
    }

    @Transactional
    public BookingResponseDTO updateBookingStatus(UUID bookingId, BookingRequest.BookingStatus newStatus) {
        User landlord = getCurrentUser();
        BookingRequest booking = bookingRepository.findById(bookingId).orElseThrow(() ->
                new ResourceNotFoundException("Booking request not found"));

        if (!booking.getProperty().getLandlord().getId().equals(landlord.getId())) {
            throw new UnauthorizedActionException("You can only manage bookings for your own properties");
        }

        booking.setStatus(newStatus);

        if (newStatus == BookingRequest.BookingStatus.APPROVED) {
            Property property = booking.getProperty();
            if (property.getAvailableRooms() != null && property.getAvailableRooms() > 0) {
                property.setAvailableRooms(property.getAvailableRooms() - 1);
                if (property.getAvailableRooms() == 0) {
                    property.setIsAvailable(false);
                }
                propertyRepository.save(property);
            }
        }
        return mapToResponse(bookingRepository.save(booking));
    }

    private BookingResponseDTO mapToResponse(BookingRequest b) {
        return new BookingResponseDTO(
                b.getId(),
                b.getProperty().getId(),
                b.getProperty().getTitle(),
                b.getTenant().getId(),
                b.getTenant().getFullName(),
                b.getTenant().getPhoneNumber(),
                b.getMoveInDate(),
                b.getMessage(),
                b.getStatus(),
                b.getCreatedAt()
        );
    }
}
