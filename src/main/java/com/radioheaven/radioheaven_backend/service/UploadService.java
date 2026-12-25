package com.radioheaven.radioheaven_backend.service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;
import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
public class UploadService {

    private static final long MAX_FILE_SIZE = 250L * 1024 * 1024;
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("mp3", "m4a", "aac", "wav", "flac", "ogg");

    private final R2PresignerService r2PresignerService;

    public UploadService(R2PresignerService r2PresignerService) {
        this.r2PresignerService = r2PresignerService;
    }

    public PresignedUploadResponse createUpload(PresignedUploadRequest request) {
        if (!r2PresignerService.isConfigured()) {
            throw new IllegalStateException("R2 storage is not configured");
        }
        if (request.getContentLength() == null || request.getContentLength() <= 0
                || request.getContentLength() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("Audio file size must be between 1 byte and 250 MB");
        }

        String extension = extensionOf(request.getFileName());
        if (!ALLOWED_EXTENSIONS.contains(extension)
                || !isAllowedAudioType(request.getContentType())) {
            throw new IllegalArgumentException("Unsupported audio file type");
        }

        String objectKey = "music/" + UUID.randomUUID() + "." + extension;
        Instant expiresAt = Instant.now().plus(Duration.ofMinutes(15));

        try (var presigner = r2PresignerService.presigner()) {
            PutObjectRequest putObject = PutObjectRequest.builder()
                    .bucket(r2PresignerService.bucket())
                    .key(objectKey)
                    .contentType(request.getContentType())
                    .contentLength(request.getContentLength())
                    .build();

            var presigned = presigner.presignPutObject(PutObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofMinutes(15))
                    .putObjectRequest(putObject)
                    .build());

            return new PresignedUploadResponse(
                    presigned.url().toString(),
                    objectKey,
                    expiresAt,
                    Map.of("Content-Type", request.getContentType(),
                            "Content-Length", request.getContentLength().toString())
            );
        }
    }

    private String extensionOf(String fileName) {
        String name = fileName == null ? "" : fileName.trim().toLowerCase(Locale.ROOT);
        int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
        name = name.substring(slash + 1);
        int dot = name.lastIndexOf('.');
        return dot >= 0 ? name.substring(dot + 1) : "";
    }

    private boolean isAllowedAudioType(String contentType) {
        if (contentType == null) return false;
        String normalized = contentType.toLowerCase(Locale.ROOT);
        return normalized.equals("audio/mpeg")
                || normalized.equals("audio/mp4")
                || normalized.equals("audio/x-m4a")
                || normalized.equals("audio/aac")
                || normalized.equals("audio/wav")
                || normalized.equals("audio/x-wav")
                || normalized.equals("audio/flac")
                || normalized.equals("audio/ogg");
    }
}
