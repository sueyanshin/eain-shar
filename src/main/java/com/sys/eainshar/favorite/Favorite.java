package com.sys.eainshar.favorite;

import com.sys.eainshar.property.Property;
import com.sys.eainshar.user.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table (name = "favorites" ,uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id","property_id"})
})
@Data
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
   private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id",nullable = false)
    private Property property;

    private LocalDateTime savedAt = LocalDateTime.now();

}
