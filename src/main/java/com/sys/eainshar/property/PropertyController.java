package com.sys.eainshar.property;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {
    private final PropertyService propertyService;

    @GetMapping("{id}")
    public ResponseEntity<PropertyResponseDTO> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PropertyResponseDTO>> search(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String township,
            @RequestParam(required = false) Property.PropertyType propertyType,
            @RequestParam(required = false) BigDecimal maxPrice,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable
    ) {
        return ResponseEntity.ok(propertyService.searchProperty(city, township, propertyType, maxPrice, pageable));
    }

    @PostMapping
    public ResponseEntity<PropertyResponseDTO> addProperty(@Valid @RequestBody PropertyRequestDTO property) {
        return ResponseEntity.ok(propertyService.createProperty(property));
    }

    @PutMapping("{id}")
    public ResponseEntity<PropertyResponseDTO> updateProperty(@PathVariable UUID id, @Valid @RequestBody PropertyRequestDTO request) {
        return ResponseEntity.ok(propertyService.updateProperty(id, request));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable UUID id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }

}
