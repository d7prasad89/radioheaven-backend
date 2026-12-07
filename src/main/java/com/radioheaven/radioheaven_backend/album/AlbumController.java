package com.radioheaven.radioheaven_backend.album;

import com.radioheaven.radioheaven_backend.song.Song;
import com.radioheaven.radioheaven_backend.song.SongService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
@Tag(name = "Album API", description = "Public album catalog and admin album management for the React music tab")
public class AlbumController {

    private final AlbumService albumService;
    private final SongService songService;

    public AlbumController(AlbumService albumService, SongService songService) {
        this.albumService = albumService;
        this.songService = songService;
    }

    @Operation(summary = "Get all albums", description = "Returns a paginated list of albums for the music catalog.", responses = {
            @ApiResponse(responseCode = "200", description = "Albums found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Album.class)))
    })
    @GetMapping("/public/albums")
    public ResponseEntity<List<Album>> getAlbums(
            @Parameter(description = "Page number starting at 0") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(albumService.getAlbums(page, size).getContent());
    }

    @Operation(summary = "Get featured albums", description = "Returns albums flagged as featured for the homepage or music landing page.", responses = {
            @ApiResponse(responseCode = "200", description = "Featured albums returned",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Album.class)))
    })
    @GetMapping("/public/albums/featured")
    public ResponseEntity<List<Album>> getFeaturedAlbums() {
        return ResponseEntity.ok(albumService.getFeaturedAlbums());
    }

    @Operation(summary = "Get album by id", description = "Returns a single album by its identifier.", responses = {
            @ApiResponse(responseCode = "200", description = "Album found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Album.class))),
            @ApiResponse(responseCode = "404", description = "Album not found")
    })
    @GetMapping("/public/albums/{id}")
    public ResponseEntity<Album> getAlbumById(@Parameter(description = "Album ID") @PathVariable Long id) {
        Album album = albumService.getAlbumById(id);
        if (album == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(album);
    }

    @Operation(summary = "Get songs from an album", description = "Returns all songs that belong to the selected album for album detail pages.", responses = {
            @ApiResponse(responseCode = "200", description = "Songs returned",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Song.class))),
            @ApiResponse(responseCode = "404", description = "Album not found")
    })
    @GetMapping("/public/albums/{id}/songs")
    public ResponseEntity<List<Song>> getSongsFromAlbum(@Parameter(description = "Album ID") @PathVariable Long id,
                                                       @Parameter(description = "Page number starting at 0") @RequestParam(defaultValue = "0") int page,
                                                       @Parameter(description = "Page size") @RequestParam(defaultValue = "50") int size) {
        Album album = albumService.getAlbumById(id);
        if (album == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(songService.getSongsByAlbum(id, page, size).getContent());
    }

    @Operation(summary = "Create album", description = "Creates a new album for the music catalog.", responses = {
            @ApiResponse(responseCode = "200", description = "Album created",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Album.class)))
    })
    @PostMapping("/admin/albums")
    public ResponseEntity<Album> createAlbum(@Valid @RequestBody AlbumDTO dto) {
        Album album = new Album();
        album.setTitle(dto.getTitle());
        album.setArtist(dto.getArtist());
        album.setDescription(dto.getDescription());
        album.setCoverImageUrl(dto.getCoverImageUrl());
        album.setArtistId(dto.getArtistId());
        album.setReleaseYear(dto.getReleaseYear());
        album.setTotalTracks(dto.getTotalTracks() == null ? 0 : dto.getTotalTracks());
        album.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));
        return ResponseEntity.ok(albumService.saveAlbum(album));
    }

    @Operation(summary = "Update album", description = "Updates album metadata for the music catalog.", responses = {
            @ApiResponse(responseCode = "200", description = "Album updated",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Album.class))),
            @ApiResponse(responseCode = "404", description = "Album not found")
    })
    @PutMapping("/admin/albums/{id}")
    public ResponseEntity<Album> updateAlbum(@Parameter(description = "Album ID") @PathVariable Long id, @Valid @RequestBody AlbumDTO dto) {
        Album existing = albumService.getAlbumById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        existing.setTitle(dto.getTitle());
        existing.setArtist(dto.getArtist());
        existing.setDescription(dto.getDescription());
        existing.setCoverImageUrl(dto.getCoverImageUrl());
        existing.setArtistId(dto.getArtistId());
        existing.setReleaseYear(dto.getReleaseYear());
        existing.setTotalTracks(dto.getTotalTracks() == null ? 0 : dto.getTotalTracks());
        existing.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));
        return ResponseEntity.ok(albumService.saveAlbum(existing));
    }

    @Operation(summary = "Delete album", description = "Deletes an album and its metadata.", responses = {
            @ApiResponse(responseCode = "204", description = "Album deleted"),
            @ApiResponse(responseCode = "404", description = "Album not found")
    })
    @DeleteMapping("/admin/albums/{id}")
    public ResponseEntity<Void> deleteAlbum(@Parameter(description = "Album ID") @PathVariable Long id) {
        Album existing = albumService.getAlbumById(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        albumService.deleteAlbum(id);
        return ResponseEntity.noContent().build();
    }
}
