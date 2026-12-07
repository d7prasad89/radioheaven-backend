package com.radioheaven.radioheaven_backend.song;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService {
    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public Page<Song> getSongs(int page, int size) {
        return songRepository.findAll(Pageable.ofSize(size).withPage(page));
    }

    public Page<Song> getSongsByAlbum(Long albumId, int page, int size) {
        return songRepository.findByAlbumId(albumId, Pageable.ofSize(size).withPage(page));
    }

    public Song saveSong(Song song) {
        songRepository.save(song);
        return song;
    }

    public boolean songExistsByTitle(String title) {
        return songRepository.existsByTitle(title);
    }

    public Song getSongById(Long id) {
        return songRepository.findById(id).orElse(null);
    }

    public Page<Song> getSongsByArtist(Long artistId, int page, int size) {
        return songRepository.findByArtistId(artistId, Pageable.ofSize(size).withPage(page));
    }

    public Page<TrackDTO> getTrackPage(int page, int size) {
        return songRepository.findAll(Pageable.ofSize(size).withPage(page)).map(this::toTrackDTO);
    }

    public List<TrackDTO> searchTracks(String query, int page, int size) {
        return songRepository.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
                        query, query, Pageable.ofSize(size).withPage(page))
                .getContent().stream()
                .map(this::toTrackDTO)
                .toList();
    }

    public TrackDTO toTrackDTO(Song song) {
        String artistName = song.getArtist() == null ? "" : song.getArtist();
        return new TrackDTO(
                song.getId(),
                song.getTitle(),
                song.getLengthInSeconds(),
                song.getAlbumId(),
                song.getAlbum(),
                song.getArtistId() == null ? List.of() : List.of(song.getArtistId()),
                artistName.isBlank() ? List.of() : List.of(artistName),
                song.getCoverImageUrl(),
                song.isFavorite()
        );
    }

    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }
}
