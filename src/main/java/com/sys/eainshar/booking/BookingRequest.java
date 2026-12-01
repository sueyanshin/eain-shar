package com.sys.eainshar.booking;

import com.sys.eainshar.property.Property;
import com.sys.eainshar.user.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity()
@Table(name = "booking_request")
@Data
public class BookingRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    public User tenant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id", nullable = false)
    public Property property;

    @Column(nullable = false)
    public LocalDate moveInDate;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    public LocalDateTime createdAt = LocalDateTime.now();

    public enum BookingStatus {
        PENDING, APPROVED, REJECTED, CANCELED
    }


}
