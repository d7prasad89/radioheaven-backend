package com.radioheaven.radioheaven_backend.song;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackDTO {
    private Long id;
    private String title;
    private Integer durationSeconds;
    private Long albumId;
    private String albumTitle;
    private List<Long> artistIds;
    private List<String> artistNames;
    private String coverImageUrl;
    private Boolean isFavorite;
}
