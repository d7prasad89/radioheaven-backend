package com.radioheaven.radioheaven_backend.sermon;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SermonRepository extends JpaRepository<Sermon, Long> {
    boolean existsByTitle(String title);
    Page<Sermon> findByFeaturedTrue(Pageable pageable);
    Page<Sermon> findByCategoryIgnoreCase(String category, Pageable pageable);
}
