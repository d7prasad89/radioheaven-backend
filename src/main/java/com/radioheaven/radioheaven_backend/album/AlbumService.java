package com.radioheaven.radioheaven_backend.album;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public Page<Album> getAlbums(int page, int size) {
        return albumRepository.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt")));
    }

    public Album getAlbumById(Long id) {
        return albumRepository.findById(id).orElse(null);
    }

    public Page<Album> getAlbumsByArtist(Long artistId, int page, int size) {
        return albumRepository.findByArtistId(artistId, PageRequest.of(page, size));
    }

    public List<Album> getFeaturedAlbums() {
        return albumRepository.findAll().stream()
                .filter(Album::isFeatured)
                .toList();
    }

    public Album saveAlbum(Album album) {
        return albumRepository.save(album);
    }

    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}
