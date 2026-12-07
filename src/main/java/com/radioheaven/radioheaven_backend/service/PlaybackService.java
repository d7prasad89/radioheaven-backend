package com.radioheaven.radioheaven_backend.service;

import com.radioheaven.radioheaven_backend.song.PlaybackDTO;
import com.radioheaven.radioheaven_backend.song.Song;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.time.Duration;
import java.time.Instant;

@Service
public class PlaybackService {

    @Value("${AWS_S3_BUCKET:}")
    private String bucket;

    @Value("${AWS_REGION:us-east-1}")
    private String region;

    public PlaybackDTO createPlaybackUrl(Song song) {
        Instant expiresAt = Instant.now().plus(Duration.ofMinutes(15));

        if (bucket.isBlank() || song.getStorageKey() == null || song.getStorageKey().isBlank()) {
            if (song.getAudioUrl() == null || song.getAudioUrl().isBlank()) {
                throw new IllegalStateException("Track has no playable audio source");
            }
            return new PlaybackDTO(song.getAudioUrl(), expiresAt);
        }

        try (S3Presigner presigner = S3Presigner.builder().region(Region.of(region)).build()) {
            var getObject = software.amazon.awssdk.services.s3.model.GetObjectRequest.builder()
                    .bucket(bucket)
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
