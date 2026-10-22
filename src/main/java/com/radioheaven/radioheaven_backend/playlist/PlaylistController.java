package com.radioheaven.radioheaven_backend.playlist;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @GetMapping("/playlists")
    public ResponseEntity<List<Playlist>> getPlaylists() {
        String firebaseUid = getAuthenticatedUid();
        return ResponseEntity.ok(playlistService.getPlaylistsForUser(firebaseUid));
    }

    @PostMapping("/playlists")
    public ResponseEntity<Playlist> createPlaylist(@RequestParam String name,
                                                 @RequestParam(required = false) String description,
                                                 @RequestParam(defaultValue = "false") boolean isPublic) {
        String firebaseUid = getAuthenticatedUid();
        return ResponseEntity.ok(playlistService.createPlaylist(firebaseUid, name, description, isPublic));
    }

    @GetMapping("/playlists/{playlistId}/items")
    public ResponseEntity<List<PlaylistItem>> getItems(@PathVariable Long playlistId) {
        String firebaseUid = getAuthenticatedUid();
        List<PlaylistItem> items = playlistService.getItemsForPlaylist(playlistId);
        return ResponseEntity.ok(items);
    }

    @PostMapping("/playlists/{playlistId}/items")
    public ResponseEntity<PlaylistItem> addItem(@PathVariable Long playlistId,
                                              @RequestParam String mediaType,
                                              @RequestParam Long mediaId) {
        String firebaseUid = getAuthenticatedUid();
        return ResponseEntity.ok(playlistService.addItemToPlaylist(firebaseUid, playlistId, mediaType, mediaId));
    }

    @DeleteMapping("/playlists/{playlistId}/items")
    public ResponseEntity<Void> removeItem(@PathVariable Long playlistId,
                                         @RequestParam String mediaType,
                                         @RequestParam Long mediaId) {
        String firebaseUid = getAuthenticatedUid();
        playlistService.removeItemFromPlaylist(firebaseUid, playlistId, mediaType, mediaId);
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
