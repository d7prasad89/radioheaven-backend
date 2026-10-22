package com.radioheaven.radioheaven_backend.sermon;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SermonService {

    private final SermonRepository sermonRepository;

    public SermonService(SermonRepository sermonRepository) {
        this.sermonRepository = sermonRepository;
    }

    public Page<Sermon> getSermons(int page, int size) {
        return sermonRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Sermon> getFeaturedSermons(int page, int size) {
        return sermonRepository.findByFeaturedTrue(PageRequest.of(page, size));
    }

    public Page<Sermon> getByCategory(String category, int page, int size) {
        return sermonRepository.findByCategoryIgnoreCase(category, PageRequest.of(page, size));
    }

    public Sermon saveSermon(Sermon sermon) {
        return sermonRepository.save(sermon);
    }

    public Sermon getById(Long id) {
        return sermonRepository.findById(id).orElse(null);
    }

    public boolean sermonExistsByTitle(String title) {
        return sermonRepository.existsByTitle(title);
    }

    public void deleteSermon(Long id) {
        sermonRepository.deleteById(id);
    }
}
