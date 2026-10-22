package com.radioheaven.radioheaven_backend.media;

public record MediaSummaryDTO(
        Long id,
        String type,
        String title,
        String speaker,
        String category,
        String coverImageUrl,
        String audioUrl,
        Integer durationSeconds,
        Boolean featured
) {
}
