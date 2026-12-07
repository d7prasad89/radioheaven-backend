package com.radioheaven.radioheaven_backend.song;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class PlaybackDTO {
    private String url;
    private Instant expiresAt;
}
