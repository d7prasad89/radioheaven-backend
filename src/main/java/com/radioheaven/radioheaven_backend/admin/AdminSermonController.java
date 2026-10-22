package com.radioheaven.radioheaven_backend.admin;

import com.radioheaven.radioheaven_backend.sermon.Sermon;
import com.radioheaven.radioheaven_backend.sermon.SermonDTO;
import com.radioheaven.radioheaven_backend.sermon.SermonService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminSermonController {

    private final SermonService sermonService;

    public AdminSermonController(SermonService sermonService) {
        this.sermonService = sermonService;
    }

    @PostMapping("/sermons")
    public ResponseEntity<Sermon> createSermon(@Valid @RequestBody SermonDTO dto) {
        if (sermonService.sermonExistsByTitle(dto.getTitle())) {
            throw new IllegalArgumentException("Sermon with the same title already exists");
        }

        Sermon sermon = new Sermon();
        sermon.setTitle(dto.getTitle());
        sermon.setPreacher(dto.getPreacher());
        sermon.setCategory(dto.getCategory());
        sermon.setDurationSeconds(dto.getDurationSeconds());
        sermon.setDescription(dto.getDescription());
        sermon.setAudioUrl(dto.getAudioUrl());
        sermon.setCoverImageUrl(dto.getCoverImageUrl());
        sermon.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));

        return ResponseEntity.ok(sermonService.saveSermon(sermon));
    }

    @PutMapping("/sermons/{id}")
    public ResponseEntity<Sermon> updateSermon(@PathVariable Long id, @Valid @RequestBody SermonDTO dto) {
        Sermon existing = sermonService.getById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Sermon not found");
        }

        existing.setTitle(dto.getTitle());
        existing.setPreacher(dto.getPreacher());
        existing.setCategory(dto.getCategory());
        existing.setDurationSeconds(dto.getDurationSeconds());
        existing.setDescription(dto.getDescription());
        existing.setAudioUrl(dto.getAudioUrl());
        existing.setCoverImageUrl(dto.getCoverImageUrl());
        existing.setFeatured(Boolean.TRUE.equals(dto.getFeatured()));

        return ResponseEntity.ok(sermonService.saveSermon(existing));
    }

    @DeleteMapping("/sermons/{id}")
    public ResponseEntity<Void> deleteSermon(@PathVariable Long id) {
        Sermon existing = sermonService.getById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Sermon not found");
        }
        sermonService.deleteSermon(id);
        return ResponseEntity.noContent().build();
    }
}
