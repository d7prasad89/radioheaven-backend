package com.radioheaven.radioheaven_backend.sermon;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SermonController {

    private final SermonService sermonService;

    public SermonController(SermonService sermonService) {
        this.sermonService = sermonService;
    }

    @GetMapping("/public/sermons")
    public ResponseEntity<Page<Sermon>> getSermons(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(sermonService.getSermons(page, size));
    }

    @GetMapping("/public/sermons/featured")
    public ResponseEntity<Page<Sermon>> getFeaturedSermons(@RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(sermonService.getFeaturedSermons(page, size));
    }

    @GetMapping("/public/sermons/category/{category}")
    public ResponseEntity<Page<Sermon>> getSermonsByCategory(@PathVariable String category,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(sermonService.getByCategory(category, page, size));
    }

    @GetMapping("/public/sermons/{id}")
    public ResponseEntity<Sermon> getSermonById(@PathVariable Long id) {
        Sermon sermon = sermonService.getById(id);
        if (sermon == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(sermon);
    }

}
