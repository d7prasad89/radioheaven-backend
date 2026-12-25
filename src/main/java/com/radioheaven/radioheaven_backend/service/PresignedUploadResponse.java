package com.radioheaven.radioheaven_backend.service;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.Map;

@Data
@AllArgsConstructor
public class PresignedUploadResponse {
    private String uploadUrl;
    private String objectKey;
    private Instant expiresAt;
    private Map<String, String> requiredHeaders;
}
