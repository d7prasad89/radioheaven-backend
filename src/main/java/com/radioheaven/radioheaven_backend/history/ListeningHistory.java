package com.radioheaven.radioheaven_backend.history;

import com.radioheaven.radioheaven_backend.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "listening_history")
@Getter
@Setter
@NoArgsConstructor
public class ListeningHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "track_id", nullable = false)
    private Long trackId;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    @Column(name = "listened_seconds", nullable = false)
    private Integer listenedSeconds;

    @Column(nullable = false)
    private boolean completed;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
}
