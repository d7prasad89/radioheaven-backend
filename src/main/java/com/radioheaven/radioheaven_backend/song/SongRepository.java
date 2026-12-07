package com.radioheaven.radioheaven_backend.song;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SongRepository extends JpaRepository<Song, Long>,
org.springframework.data.repository.PagingAndSortingRepository<Song, Long> {
    boolean existsByTitle(String title);
    Page<Song> findByAlbumId(Long albumId, Pageable pageable);
    Page<Song> findByArtistId(Long artistId, Pageable pageable);
    Page<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title, String artist, Pageable pageable);
}
