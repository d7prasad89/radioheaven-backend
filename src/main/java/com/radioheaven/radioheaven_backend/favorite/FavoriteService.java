package com.radioheaven.radioheaven_backend.favorite;

import com.radioheaven.radioheaven_backend.user.User;
import com.radioheaven.radioheaven_backend.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;

    public FavoriteService(FavoriteRepository favoriteRepository, UserRepository userRepository) {
        this.favoriteRepository = favoriteRepository;
        this.userRepository = userRepository;
    }

    public List<Favorite> getFavoritesForUser(String firebaseUid) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return favoriteRepository.findByUser(user);
    }

    public Favorite addFavorite(String firebaseUid, String mediaType, Long mediaId) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Optional<Favorite> existing = favoriteRepository.findByUserAndMediaTypeAndMediaId(user, mediaType, mediaId);
        if (existing.isPresent()) {
            return existing.get();
        }

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setMediaType(mediaType);
        favorite.setMediaId(mediaId);
        return favoriteRepository.save(favorite);
    }

    @Transactional
    public void removeFavorite(String firebaseUid, String mediaType, Long mediaId) {
        User user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        favoriteRepository.deleteByUserAndMediaTypeAndMediaId(user, mediaType, mediaId);
    }
}
