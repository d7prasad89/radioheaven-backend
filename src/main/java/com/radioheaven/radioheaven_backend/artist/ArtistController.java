package com.radioheaven.radioheaven_backend.artist;

import com.radioheaven.radioheaven_backend.album.Album;
import com.radioheaven.radioheaven_backend.album.AlbumService;
import com.radioheaven.radioheaven_backend.song.Song;
import com.radioheaven.radioheaven_backend.song.SongService;
import com.radioheaven.radioheaven_backend.song.TrackDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Artist API", description = "Public artist catalog and artist discography")
public class ArtistController {

    private final ArtistService artistService;
    private final AlbumService albumService;
    private final SongService songService;

    public ArtistController(ArtistService artistService, AlbumService albumService, SongService songService) {
        this.artistService = artistService;
        this.albumService = albumService;
        this.songService = songService;
    }

    @Operation(summary = "Get artists")
    @GetMapping("/public/artists")
    public Page<Artist> getArtists(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "20") int size) {
        return artistService.getArtists(page, size);
    }

    @Operation(summary = "Get artist detail")
    @GetMapping("/public/artists/{artistId}")
    public ResponseEntity<Artist> getArtist(@PathVariable Long artistId) {
        Artist artist = artistService.getById(artistId);
        return artist == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(artist);
    }

    @Operation(summary = "Get artist albums")
    @GetMapping("/public/artists/{artistId}/albums")
    public ResponseEntity<Page<Album>> getArtistAlbums(@PathVariable Long artistId,
                                                       @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "20") int size) {
        if (artistService.getById(artistId) == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(albumService.getAlbumsByArtist(artistId, page, size));
    }

    @Operation(summary = "Get artist tracks")
    @GetMapping("/public/artists/{artistId}/tracks")
    public ResponseEntity<Page<TrackDTO>> getArtistTracks(@PathVariable Long artistId,
                                                          @RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "50") int size) {
        if (artistService.getById(artistId) == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(songService.getSongsByArtist(artistId, page, size).map(songService::toTrackDTO));
    }

    @PostMapping("/admin/artists")
    public ResponseEntity<Artist> createArtist(@Valid @RequestBody ArtistDTO dto) {
        Artist artist = new Artist();
        artist.setName(dto.getName());
        artist.setBiography(dto.getBiography());
        artist.setImageUrl(dto.getImageUrl());
        artist.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));
        return ResponseEntity.ok(artistService.save(artist));
    }

    @PutMapping("/admin/artists/{artistId}")
    public ResponseEntity<Artist> updateArtist(@PathVariable Long artistId,
                                               @Valid @RequestBody ArtistDTO dto) {
        Artist artist = artistService.getById(artistId);
        if (artist == null) return ResponseEntity.notFound().build();
        artist.setName(dto.getName());
        artist.setBiography(dto.getBiography());
        artist.setImageUrl(dto.getImageUrl());
        artist.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));
        return ResponseEntity.ok(artistService.save(artist));
    }
}
