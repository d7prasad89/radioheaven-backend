package com.radioheaven.radioheaven_backend.history;

import com.radioheaven.radioheaven_backend.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListeningHistoryRepository extends JpaRepository<ListeningHistory, Long> {
    Page<ListeningHistory> findByUserOrderByStartedAtDesc(User user, Pageable pageable);
}
