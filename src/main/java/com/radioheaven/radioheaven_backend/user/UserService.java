package com.radioheaven.radioheaven_backend.user;

import com.google.firebase.auth.FirebaseToken;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getOrCreateUser(FirebaseToken firebaseToken) {
        String email = firebaseToken.getEmail();
        String firebaseUid = firebaseToken.getUid();

        Optional<User> existingUser = userRepository.findByFirebaseUid(firebaseUid);
        if (existingUser.isPresent()) {
            return existingUser.get();
        }

        User user = new User();
        user.setFirebaseUid(firebaseUid);
        user.setEmail(email == null ? firebaseUid + "@firebase.local" : email);
        user.setDisplayName(firebaseToken.getName() == null ? firebaseToken.getUid() : firebaseToken.getName());
        user.setRole(UserRole.USER);
        return userRepository.save(user);
    }
}
