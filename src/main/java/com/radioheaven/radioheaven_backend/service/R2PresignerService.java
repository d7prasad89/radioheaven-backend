package com.radioheaven.radioheaven_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.net.URI;

@Service
public class R2PresignerService {

    @Value("${R2_ENDPOINT:}")
    private String endpoint;

    @Value("${R2_ACCOUNT_ID:}")
    private String accountId;

    @Value("${R2_ACCESS_KEY_ID:${AWS_ACCESS_KEY_ID:}}")
    private String accessKeyId;

    @Value("${R2_SECRET_ACCESS_KEY:${AWS_SECRET_ACCESS_KEY:}}")
    private String secretAccessKey;

    public boolean isConfigured() {
        return !accessKeyId.isBlank() && !secretAccessKey.isBlank()
                && !bucket().isBlank() && !resolvedEndpoint().isBlank();
    }

    @Value("${R2_BUCKET:${AWS_S3_BUCKET:}}")
    private String bucket;

    public String bucket() {
        return bucket;
    }

    private String resolvedEndpoint() {
        if (!endpoint.isBlank()) return endpoint;
        if (!accountId.isBlank()) return "https://" + accountId + ".r2.cloudflarestorage.com";
        return "";
    }

    public S3Presigner presigner() {
        if (!isConfigured()) {
            throw new IllegalStateException("R2 storage is not configured");
        }
        return S3Presigner.builder()
                .region(Region.of("auto"))
                .endpointOverride(URI.create(resolvedEndpoint()))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(accessKeyId, secretAccessKey)))
                .serviceConfiguration(S3Configuration.builder()
                        .pathStyleAccessEnabled(true)
                        .chunkedEncodingEnabled(false)
                        .build())
                .build();
    }
}
