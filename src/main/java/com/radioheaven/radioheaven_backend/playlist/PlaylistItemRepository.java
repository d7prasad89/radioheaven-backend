package com.radioheaven.radioheaven_backend.playlist;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlaylistItemRepository extends JpaRepository<PlaylistItem, Long> {
    List<PlaylistItem> findByPlaylist(Playlist playlist);
    Optional<PlaylistItem> findByPlaylistAndMediaTypeAndMediaId(Playlist playlist, String mediaType, Long mediaId);
    void deleteByPlaylistAndMediaTypeAndMediaId(Playlist playlist, String mediaType, Long mediaId);
}
