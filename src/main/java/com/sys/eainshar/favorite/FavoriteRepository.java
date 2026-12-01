package com.sys.eainshar.favorite;

import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FavoriteRepository extends JpaRepository<Favorite, UUID> {
    List<Favorite> findByUserIdOrderBySavedAtDesc(UUID userId);

    Optional<Favorite> findByUserIdAndPropertyId(UUID userId, UUID propertyId);
}
