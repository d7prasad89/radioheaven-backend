package com.radioheaven.radioheaven_backend.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import com.radioheaven.radioheaven_backend.user.User;
import com.radioheaven.radioheaven_backend.user.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuthController {

    private final FirebaseAuth firebaseAuth;
    private final UserService userService;

    public AuthController(ObjectProvider<FirebaseAuth> firebaseAuthProvider, UserService userService) {
        this.firebaseAuth = firebaseAuthProvider.getIfAvailable();
        this.userService = userService;
    }

    @PostMapping("/public/auth/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        if (firebaseAuth == null) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new LoginResponse(null, null, null, "AUTH_DISABLED"));
        }

        FirebaseToken firebaseToken;
        try {
            firebaseToken = firebaseAuth.verifyIdToken(request.token());
        } catch (FirebaseAuthException exception) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse(null, null, null, "INVALID_FIREBASE_TOKEN"));
        }
        User user = userService.getOrCreateUser(firebaseToken);

        LoginResponse response = new LoginResponse(
                user.getFirebaseUid(),
                user.getEmail(),
                user.getDisplayName(),
                user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<Void> logout() {
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/auth/me")
    public ResponseEntity<LoginResponse> me() {
        Object principal = SecurityContextHolder.getContext().getAuthentication() != null
                ? SecurityContextHolder.getContext().getAuthentication().getPrincipal()
                : null;

        if (principal == null) {
            return ResponseEntity.status(401).build();
        }

        String uid = principal.toString();
        return ResponseEntity.ok(new LoginResponse(uid, uid + "@firebase.local", uid, "USER"));
    }
}
