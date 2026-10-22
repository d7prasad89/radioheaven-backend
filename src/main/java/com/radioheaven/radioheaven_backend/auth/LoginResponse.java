package com.radioheaven.radioheaven_backend.auth;

public record LoginResponse(String uid, String email, String displayName, String role) {
}
