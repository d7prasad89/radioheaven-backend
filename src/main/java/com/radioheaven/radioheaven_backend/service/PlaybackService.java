package com.radioheaven.radioheaven_backend.service;

import com.radioheaven.radioheaven_backend.song.PlaybackDTO;
import com.radioheaven.radioheaven_backend.song.Song;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.time.Duration;
import java.time.Instant;

@Service
public class PlaybackService {

    @Value("${AWS_S3_BUCKET:}")
    private String bucket;

    private final R2PresignerService r2PresignerService;

    public PlaybackService(R2PresignerService r2PresignerService) {
        this.r2PresignerService = r2PresignerService;
    }

    public PlaybackDTO createPlaybackUrl(Song song) {
        Instant expiresAt = Instant.now().plus(Duration.ofMinutes(15));

        String effectiveBucket = r2PresignerService.bucket().isBlank() ? bucket : r2PresignerService.bucket();
        if (effectiveBucket.isBlank() || song.getStorageKey() == null || song.getStorageKey().isBlank()) {
            if (song.getAudioUrl() == null || song.getAudioUrl().isBlank()) {
                throw new IllegalStateException("Track has no playable audio source");
            }
            return new PlaybackDTO(song.getAudioUrl(), expiresAt);
        }

        if (!r2PresignerService.isConfigured()) {
            throw new IllegalStateException("R2 storage is not configured");
        }
        try (var presigner = r2PresignerService.presigner()) {
            var getObject = software.amazon.awssdk.services.s3.model.GetObjectRequest.builder()
                    .bucket(effectiveBucket)
                    .key(song.getStorageKey())
                    .build();
            var presigned = presigner.presignGetObject(GetObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofMinutes(15))
                    .getObjectRequest(getObject)
                    .build());
            return new PlaybackDTO(presigned.url().toString(), expiresAt);
        }
    }
}
