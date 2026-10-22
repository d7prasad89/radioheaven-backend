package com.radioheaven.radioheaven_backend.auth;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank String token) {
}
