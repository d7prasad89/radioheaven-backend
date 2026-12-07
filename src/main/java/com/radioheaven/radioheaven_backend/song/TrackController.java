package com.radioheaven.radioheaven_backend.song;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@Tag(name = "Track API", description = "Public track catalog for music and player clients")
public class TrackController {

    private final SongService songService;

    public TrackController(SongService songService) {
        this.songService = songService;
    }

    @Operation(summary = "Get tracks", description = "Returns the paginated public track catalog.")
    @GetMapping("/tracks")
    public ResponseEntity<Page<TrackDTO>> getTracks(@RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(songService.getTrackPage(page, size));
    }

    @Operation(summary = "Get track", description = "Returns a single public track catalog item.")
    @GetMapping("/tracks/{trackId}")
    public ResponseEntity<TrackDTO> getTrack(@PathVariable Long trackId) {
        Song song = songService.getSongById(trackId);
        return song == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(songService.toTrackDTO(song));
    }

    @Operation(summary = "Search tracks", description = "Search tracks by title or artist name.")
    @GetMapping("/tracks/search")
    public ResponseEntity<List<TrackDTO>> searchTracks(@RequestParam String q,
                                                       @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(songService.searchTracks(q, page, size));
    }
}
