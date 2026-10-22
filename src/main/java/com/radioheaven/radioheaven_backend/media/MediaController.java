package com.radioheaven.radioheaven_backend.media;

import com.radioheaven.radioheaven_backend.sermon.Sermon;
import com.radioheaven.radioheaven_backend.sermon.SermonService;
import com.radioheaven.radioheaven_backend.song.Song;
import com.radioheaven.radioheaven_backend.song.SongService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MediaController {

    private final SongService songService;
    private final SermonService sermonService;

    public MediaController(SongService songService, SermonService sermonService) {
        this.songService = songService;
        this.sermonService = sermonService;
    }

    @GetMapping("/public/media/search")
    public ResponseEntity<List<MediaSummaryDTO>> search(@RequestParam String q,
                                                       @RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "10") int size) {
        List<MediaSummaryDTO> results = new ArrayList<>();

        Page<Song> songs = songService.getSongs(page, size);
        songs.getContent().stream()
                .filter(song -> song.getTitle().toLowerCase().contains(q.toLowerCase())
                        || song.getArtist().toLowerCase().contains(q.toLowerCase()))
                .forEach(song -> results.add(new MediaSummaryDTO(
                        song.getId(),
                        "song",
                        song.getTitle(),
                        song.getArtist(),
                        song.getAlbum(),
                        song.getCoverImageUrl(),
                        song.getAudioUrl(),
                        song.getLengthInSeconds(),
                        song.isFavorite()
                )));

        Page<Sermon> sermons = sermonService.getSermons(page, size);
        sermons.getContent().stream()
                .filter(sermon -> sermon.getTitle().toLowerCase().contains(q.toLowerCase())
                        || sermon.getPreacher().toLowerCase().contains(q.toLowerCase())
                        || sermon.getCategory().toLowerCase().contains(q.toLowerCase()))
                .forEach(sermon -> results.add(new MediaSummaryDTO(
                        sermon.getId(),
                        "sermon",
                        sermon.getTitle(),
                        sermon.getPreacher(),
                        sermon.getCategory(),
                        sermon.getCoverImageUrl(),
                        sermon.getAudioUrl(),
                        sermon.getDurationSeconds(),
                        sermon.isFeatured()
                )));

        return ResponseEntity.ok(results);
    }

    @GetMapping("/public/media/featured")
    public ResponseEntity<List<MediaSummaryDTO>> featured() {
        List<MediaSummaryDTO> results = new ArrayList<>();

        songService.getSongs(0, 10).getContent().stream()
                .filter(Song::isFavorite)
                .forEach(song -> results.add(new MediaSummaryDTO(
                        song.getId(),
                        "song",
                        song.getTitle(),
                        song.getArtist(),
                        song.getAlbum(),
                        song.getCoverImageUrl(),
                        song.getAudioUrl(),
                        song.getLengthInSeconds(),
                        song.isFavorite()
                )));

        sermonService.getFeaturedSermons(0, 10).getContent().forEach(sermon -> results.add(new MediaSummaryDTO(
                sermon.getId(),
                "sermon",
                sermon.getTitle(),
                sermon.getPreacher(),
                sermon.getCategory(),
                sermon.getCoverImageUrl(),
                sermon.getAudioUrl(),
                sermon.getDurationSeconds(),
                sermon.isFeatured()
        )));

        return ResponseEntity.ok(results);
    }
}
