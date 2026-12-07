package com.radioheaven.radioheaven_backend.artist;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ArtistService {
    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public Page<Artist> getArtists(int page, int size) {
        return artistRepository.findAll(Pageable.ofSize(size).withPage(page));
    }

    public Artist getById(Long id) {
        return artistRepository.findById(id).orElse(null);
    }

    public Artist save(Artist artist) {
        return artistRepository.save(artist);
    }
}
