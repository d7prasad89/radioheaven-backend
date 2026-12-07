package com.radioheaven.radioheaven_backend.album;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlbumDTO {

    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    private String artist;

    private String description;

    private String coverImageUrl;

    private Long artistId;

    @NotNull
    private Integer releaseYear;

    private Integer totalTracks;

    private Boolean featured;
}
