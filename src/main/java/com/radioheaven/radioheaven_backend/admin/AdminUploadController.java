package com.radioheaven.radioheaven_backend.admin;

import com.radioheaven.radioheaven_backend.service.PresignedUploadRequest;
import com.radioheaven.radioheaven_backend.service.PresignedUploadResponse;
import com.radioheaven.radioheaven_backend.service.UploadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin Storage API", description = "Secure presigned uploads to Cloudflare R2")
public class AdminUploadController {

    private final UploadService uploadService;

    public AdminUploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @Operation(summary = "Create an audio upload URL", security = @SecurityRequirement(name = "bearerAuth"))
    @PostMapping("/uploads/presigned")
    public ResponseEntity<PresignedUploadResponse> createUploadUrl(
            @Valid @RequestBody PresignedUploadRequest request) {
        return ResponseEntity.ok(uploadService.createUpload(request));
    }
}
