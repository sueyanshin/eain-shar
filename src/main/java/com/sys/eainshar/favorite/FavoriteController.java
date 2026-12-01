package com.sys.eainshar.favorite;

import com.sys.eainshar.property.PropertyResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {
    private final FavoriteService favoriteService;

    @PostMapping("/{propertyId}")
    public ResponseEntity<Map<String, String>> toggleFavorite(@PathVariable UUID propertyId) {
        String message = favoriteService.toggleFavorite(propertyId);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponseDTO>> getMyFavorites() {
        return ResponseEntity.ok(favoriteService.getMyFavorites());
    }

}
