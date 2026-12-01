package com.sys.eainshar.property;

import com.sys.eainshar.user.User;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "properties")
@Data
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PropertyType propertyType;

    @Column(nullable = false)
    private BigDecimal monthlyRent;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String township;

    @Column(nullable = false)
    private String address;

    private Integer availableRooms;
    private Boolean isAvailable = true;

    @ElementCollection
    @CollectionTable(name = "property_amenities",joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "amenity")
    private List<String> amenities; // e.g., WiFi, AC, Parking, Laundry

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "landlord_id",nullable = false)
    private User landlord;

    private LocalDateTime createdAt = LocalDateTime.now();

    public enum PropertyType{
        DORM, APARTMENT
    }

}
