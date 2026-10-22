package com.radioheaven.radioheaven_backend.favorite;

import com.radioheaven.radioheaven_backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUser(User user);
    Optional<Favorite> findByUserAndMediaTypeAndMediaId(User user, String mediaType, Long mediaId);
    void deleteByUserAndMediaTypeAndMediaId(User user, String mediaType, Long mediaId);
}
