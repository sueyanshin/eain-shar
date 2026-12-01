package com.sys.eainshar.favorite;

import com.sys.eainshar.exception.ResourceNotFoundException;
import com.sys.eainshar.property.Property;
import com.sys.eainshar.property.PropertyRepository;
import com.sys.eainshar.property.PropertyResponseDTO;
import com.sys.eainshar.property.PropertyService;
import com.sys.eainshar.security.SecurityConfig;
import com.sys.eainshar.user.User;
import com.sys.eainshar.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;
    private final PropertyService propertyService;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }

    @Transactional
    public String toggleFavorite(UUID propertyId) {
        User user = getCurrentUser();
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with ID: " + propertyId));

        Optional<Favorite> existing = favoriteRepository.findByUserIdAndPropertyId(user.getId(), propertyId);
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return "Removed from favorites";
        }
        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setProperty(property);
        favoriteRepository.save(favorite);
        return "Added to favorite";
    }

    @Transactional(readOnly = true)
    public List<PropertyResponseDTO> getMyFavorites() {
        User user = getCurrentUser();
        return favoriteRepository.findByUserIdOrderBySavedAtDesc(user.getId())
                .stream()
                .map(fav -> propertyService.getPropertyById(fav.getProperty().getId()))
                .toList();
    }

}
