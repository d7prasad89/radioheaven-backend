package com.radioheaven.radioheaven_backend.playlist;

import com.radioheaven.radioheaven_backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByUser(User user);
}
