package com.radioheaven.radioheaven_backend.favorite;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @GetMapping("/favorites")
    public ResponseEntity<List<Favorite>> getFavorites() {
        String firebaseUid = getAuthenticatedUid();
        return ResponseEntity.ok(favoriteService.getFavoritesForUser(firebaseUid));
    }

    @PostMapping("/favorites/{mediaType}/{mediaId}")
    public ResponseEntity<Favorite> addFavorite(@PathVariable String mediaType, @PathVariable Long mediaId) {
        String firebaseUid = getAuthenticatedUid();
        return ResponseEntity.ok(favoriteService.addFavorite(firebaseUid, mediaType, mediaId));
    }

    @DeleteMapping("/favorites/{mediaType}/{mediaId}")
    public ResponseEntity<Void> removeFavorite(@PathVariable String mediaType, @PathVariable Long mediaId) {
        String firebaseUid = getAuthenticatedUid();
        favoriteService.removeFavorite(firebaseUid, mediaType, mediaId);
        return ResponseEntity.noContent().build();
    }

    private String getAuthenticatedUid() {
        Object principal = SecurityContextHolder.getContext().getAuthentication() != null
                ? SecurityContextHolder.getContext().getAuthentication().getPrincipal()
                : null;
        if (principal == null) {
            throw new IllegalArgumentException("Authentication required");
        }
        return principal.toString();
    }
}
