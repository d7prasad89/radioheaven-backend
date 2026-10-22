package com.radioheaven.radioheaven_backend.playlist;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "playlist_items", uniqueConstraints = {
        @UniqueConstraint(name = "uk_playlist_items_entry", columnNames = {"playlist_id", "media_type", "media_id"})
})
@Getter
@Setter
@NoArgsConstructor
public class PlaylistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id", nullable = false)
    private Playlist playlist;

    @Column(name = "media_type", nullable = false)
    private String mediaType;

    @Column(name = "media_id", nullable = false)
    private Long mediaId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
}
