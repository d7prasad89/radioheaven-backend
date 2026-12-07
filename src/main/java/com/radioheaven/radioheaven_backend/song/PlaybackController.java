package com.radioheaven.radioheaven_backend.song;

import com.radioheaven.radioheaven_backend.service.PlaybackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracks")
@Tag(name = "Playback API", description = "Short-lived playback URL generation")
public class PlaybackController {

    private final SongService songService;
    private final PlaybackService playbackService;

    public PlaybackController(SongService songService, PlaybackService playbackService) {
        this.songService = songService;
        this.playbackService = playbackService;
    }

    @Operation(summary = "Get track playback URL", security = @SecurityRequirement(name = "bearerAuth"))
    @GetMapping("/{trackId}/playback")
    public ResponseEntity<PlaybackDTO> playback(@PathVariable Long trackId) {
        Song song = songService.getSongById(trackId);
        if (song == null) return ResponseEntity.notFound().build();
        try {
            return ResponseEntity.ok(playbackService.createPlaybackUrl(song));
        } catch (IllegalStateException exception) {
            return ResponseEntity.status(404).build();
        }
    }
}
