package com.radioheaven.radioheaven_backend.admin;

import com.radioheaven.radioheaven_backend.song.Song;
import com.radioheaven.radioheaven_backend.song.SongDTO;
import com.radioheaven.radioheaven_backend.song.SongService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminSongController {

    private final SongService songService;

    public AdminSongController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping("/songs")
    public ResponseEntity<Song> createSong(@Valid @RequestBody SongDTO dto) {
        if (songService.songExistsByTitle(dto.getTitle())) {
            throw new IllegalArgumentException("Song with the same title already exists");
        }

        Song song = new Song();
        song.setTitle(dto.getTitle());
        song.setArtist(dto.getArtist());
        song.setAlbum(dto.getAlbum());
        song.setAlbumId(dto.getAlbumId());
        song.setArtistId(dto.getArtistId());
        song.setTrackNumber(dto.getTrackNumber());
        song.setStorageKey(dto.getStorageKey());
        song.setLengthInSeconds(dto.getLengthInSeconds());
        song.setFavorite(Boolean.TRUE.equals(dto.getIsFavorite()));
        song.setAudioUrl(dto.getFileUrl());
        song.setCoverImageUrl(dto.getCoverImageURL());

        return ResponseEntity.ok(songService.saveSong(song));
    }

    @PutMapping("/songs/{id}")
    public ResponseEntity<Song> updateSong(@PathVariable Long id, @Valid @RequestBody SongDTO dto) {
        Song existing = songService.getSongById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Song not found");
        }

        existing.setTitle(dto.getTitle());
        existing.setArtist(dto.getArtist());
        existing.setAlbum(dto.getAlbum());
        existing.setAlbumId(dto.getAlbumId());
        existing.setArtistId(dto.getArtistId());
        existing.setTrackNumber(dto.getTrackNumber());
        existing.setStorageKey(dto.getStorageKey());
        existing.setLengthInSeconds(dto.getLengthInSeconds());
        existing.setFavorite(Boolean.TRUE.equals(dto.getIsFavorite()));
        existing.setAudioUrl(dto.getFileUrl());
        existing.setCoverImageUrl(dto.getCoverImageURL());

        return ResponseEntity.ok(songService.saveSong(existing));
    }

    @DeleteMapping("/songs/{id}")
    public ResponseEntity<Void> deleteSong(@PathVariable Long id) {
        Song existing = songService.getSongById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Song not found");
        }
        songService.deleteSong(id);
        return ResponseEntity.noContent().build();
    }
}
