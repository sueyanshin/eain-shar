package com.sys.eainshar.property;

import com.sys.eainshar.exception.ResourceNotFoundException;
import com.sys.eainshar.exception.UnauthorizedActionException;
import com.sys.eainshar.user.User;
import com.sys.eainshar.user.UserRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tools.jackson.databind.annotation.JsonAppend;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }

    public PropertyResponseDTO createProperty(PropertyRequestDTO request) {
        User landlord = getCurrentUser();

        Property property = new Property();
        mapRequestToEntity(request, property);
        property.setLandlord(landlord);

        return mapToResponse(property);
    }

    public PropertyResponseDTO getPropertyById(UUID id) {
        Property property = propertyRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Property not found with ID: " + id));
        return mapToResponse(property);
    }

    public Page<PropertyResponseDTO> searchProperty(String city, String township, Property.PropertyType propertyType, BigDecimal maxPrice, Pageable pageable) {
        Specification<Property> spec = ((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Only show available listings
            predicates.add(cb.isTrue(root.get("isAvailable")));

            if (city != null && !city.isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), city.toLowerCase()));
            }
            if (township != null && !township.isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("township")), township.toLowerCase()));
            }
            if (propertyType!= null) {
                predicates.add(cb.equal(root.get("propertyType"), propertyType));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("monthlyRent"), maxPrice));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        });

        return propertyRepository.findAll(spec, pageable).map(this::mapToResponse);
    }

    public PropertyResponseDTO updateProperty(UUID id, PropertyRequestDTO request) {
        Property property = propertyRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Property not found with ID: " + id));

        User currentUser = getCurrentUser();
        if (!property.getLandlord().getId().equals(currentUser.getId())) {
            throw new UnauthorizedActionException("You can only update your own properties");
        }

        mapRequestToEntity(request, property);
        return mapToResponse(propertyRepository.save(property));
    }

    public void deleteProperty(UUID id) {
        Property property = propertyRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Property not found with ID: " + id));

        User currentUser = getCurrentUser();
        if (!property.getLandlord().getId().equals(currentUser.getId())) {
            throw new UnauthorizedActionException("You can only delete your own properties");
        }
        propertyRepository.delete(property);
    }

    private void mapRequestToEntity(PropertyRequestDTO request, Property property) {
        property.setTitle(request.title());
        property.setDescription(request.description());
        property.setPropertyType(request.propertyType());
        property.setMonthlyRent(request.monthlyRent());
        property.setCity(request.city());
        property.setTownship(request.township());
        property.setAddress(request.address());
        property.setAvailableRooms(request.availableRooms());
        property.setAmenities(request.amenities());
    }

    private PropertyResponseDTO mapToResponse(Property property) {
        return new PropertyResponseDTO(
                property.getId(),
                property.getTitle(),
                property.getDescription(),
                property.getPropertyType(),
                property.getMonthlyRent(),
                property.getCity(),
                property.getAddress(),
                property.getAvailableRooms(),
                property.getIsAvailable(),
                property.getAmenities(),
                property.getLandlord().getId(),
                property.getLandlord().getFullName(),
                property.getLandlord().getPhoneNumber(),
                property.getCreatedAt()
        );
    }

}
