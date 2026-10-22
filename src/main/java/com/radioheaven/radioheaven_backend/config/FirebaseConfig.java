package com.radioheaven.radioheaven_backend.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @Bean
    @ConditionalOnProperty(name = "firebase.enabled", havingValue = "true", matchIfMissing = false)
    public FirebaseAuth firebaseAuth() throws IOException {
        String serviceAccountPath = System.getenv("FIREBASE_KEY_PATH");
        if (serviceAccountPath == null || serviceAccountPath.isEmpty()) {
            serviceAccountPath = "config/serviceAccountKey.json";
        }

        java.io.File file = new java.io.File(serviceAccountPath);
        if (!file.exists()) {
            throw new IOException("Firebase service account file not found at: " + serviceAccountPath);
        }

        try (FileInputStream serviceAccount = new FileInputStream(file)) {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }
            return FirebaseAuth.getInstance();
        }
    }
}
