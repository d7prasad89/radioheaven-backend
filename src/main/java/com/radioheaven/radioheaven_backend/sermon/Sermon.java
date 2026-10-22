package com.radioheaven.radioheaven_backend.sermon;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sermons")
@Getter
@Setter
@NoArgsConstructor
public class Sermon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String preacher;

    @Column(nullable = false)
    private String category;

    @Column(length = 2000)
    private String description;

    @Column(name = "audio_url")
    private String audioUrl;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(name = "duration_seconds")
    private int durationSeconds;

    @Column(name = "is_featured")
    private boolean featured = false;

    @Column(name = "published_at")
    private java.time.LocalDateTime publishedAt = java.time.LocalDateTime.now();
}
