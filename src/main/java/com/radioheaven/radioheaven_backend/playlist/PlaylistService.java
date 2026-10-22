package com.radioheaven.radioheaven_backend.playlist;

import com.radioheaven.radioheaven_backend.user.User;
import com.radioheaven.radioheaven_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistItemRepository playlistItemRepository;
    private final UserRepository userRepository;

    public PlaylistService(PlaylistRepository playlistRepository,
                          PlaylistItemRepository playlistItemRepository,
                          UserRepository userRepository) {
        this.playlistRepository = playlistRepository;
        this.playlistItemRepository = playlistItemRepository;
        this.userRepository = userRepository;
    }

    public List<Playlist> getPlaylistsForUser(String firebaseUid) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return playlistRepository.findByUser(user);
    }

    public Playlist createPlaylist(String firebaseUid, String name, String description, boolean publicPlaylist) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Playlist playlist = new Playlist();
        playlist.setUser(user);
        playlist.setName(name);
        playlist.setDescription(description);
        playlist.setPublicPlaylist(publicPlaylist);
        return playlistRepository.save(playlist);
    }

    public List<PlaylistItem> getItemsForPlaylist(Long playlistId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist not found"));
        return playlistItemRepository.findByPlaylist(playlist);
    }

    public PlaylistItem addItemToPlaylist(String firebaseUid, Long playlistId, String mediaType, Long mediaId) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist not found"));

        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("You do not own this playlist");
        }

        Optional<PlaylistItem> existing = playlistItemRepository.findByPlaylistAndMediaTypeAndMediaId(playlist, mediaType, mediaId);
        if (existing.isPresent()) {
            return existing.get();
        }

        PlaylistItem item = new PlaylistItem();
        item.setPlaylist(playlist);
        item.setMediaType(mediaType);
        item.setMediaId(mediaId);
        return playlistItemRepository.save(item);
    }

    @Transactional
    public void removeItemFromPlaylist(String firebaseUid, Long playlistId, String mediaType, Long mediaId) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist not found"));

        if (!playlist.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("You do not own this playlist");
        }

        playlistItemRepository.deleteByPlaylistAndMediaTypeAndMediaId(playlist, mediaType, mediaId);
    }
}
