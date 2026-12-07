package com.radioheaven.radioheaven_backend.history;

import com.radioheaven.radioheaven_backend.song.Song;
import com.radioheaven.radioheaven_backend.song.SongService;
import com.radioheaven.radioheaven_backend.song.TrackDTO;
import com.radioheaven.radioheaven_backend.user.User;
import com.radioheaven.radioheaven_backend.user.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Listening History API", description = "Listening history, trending tracks, and recommendations")
public class ListeningHistoryController {

    private final ListeningHistoryRepository repository;
    private final UserService userService;
    private final SongService songService;

    public ListeningHistoryController(ListeningHistoryRepository repository,
                                      UserService userService,
                                      SongService songService) {
        this.repository = repository;
        this.userService = userService;
        this.songService = songService;
    }

    @PostMapping("/me/listening-history")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<Void> record(@Valid @RequestBody ListeningHistoryDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) return ResponseEntity.status(401).build();
        User user = userService.getOrCreateByUid(authentication.getPrincipal().toString());
        Song track = songService.getSongById(dto.getTrackId());
        if (track == null) return ResponseEntity.badRequest().build();

        ListeningHistory history = new ListeningHistory();
        history.setUser(user);
        history.setTrackId(dto.getTrackId());
        history.setStartedAt(dto.getStartedAt() == null ? Instant.now() : dto.getStartedAt());
        history.setListenedSeconds(dto.getListenedSeconds());
        history.setCompleted(Boolean.TRUE.equals(dto.getCompleted()));
        repository.save(history);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me/listening-history")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<Page<ListeningHistory>> history(@RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "20") int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) return ResponseEntity.status(401).build();
        User user = userService.getOrCreateByUid(authentication.getPrincipal().toString());
        return ResponseEntity.ok(repository.findByUserOrderByStartedAtDesc(
                user, org.springframework.data.domain.Pageable.ofSize(size).withPage(page)));
    }

    @GetMapping("/public/trending")
    public ResponseEntity<List<TrackDTO>> trending(@RequestParam(defaultValue = "week") String period,
                                                   @RequestParam(defaultValue = "0") int page,
                                                   @RequestParam(defaultValue = "20") int size) {
        Instant cutoff = period.equals("month") ? Instant.now().minusSeconds(30L * 24 * 60 * 60)
                : Instant.now().minusSeconds(7L * 24 * 60 * 60);
        var counts = repository.findAll().stream()
                .filter(item -> item.getStartedAt() != null && item.getStartedAt().isAfter(cutoff))
                .collect(java.util.stream.Collectors.groupingBy(ListeningHistory::getTrackId, java.util.stream.Collectors.counting()))
                .entrySet().stream()
                .sorted((left, right) -> Long.compare(right.getValue(), left.getValue()))
                .skip((long) page * size)
                .limit(size)
                .map(java.util.Map.Entry::getKey)
                .map(songService::getSongById)
                .filter(java.util.Objects::nonNull)
                .map(songService::toTrackDTO)
                .toList();
        return ResponseEntity.ok(counts);
    }

    @GetMapping("/recommendations")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<List<TrackDTO>> recommendations(@RequestParam(defaultValue = "20") int limit) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) return ResponseEntity.status(401).build();
        return ResponseEntity.ok(songService.getTrackPage(0, limit).getContent().stream().toList());
    }
}
