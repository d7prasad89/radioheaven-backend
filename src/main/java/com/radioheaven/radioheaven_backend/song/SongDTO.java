package com.radioheaven.radioheaven_backend.song;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SongDTO {
    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String artist;
    @NotBlank
    private String album;
    private Long albumId;
    private Long artistId;
    private Integer trackNumber;
    private String storageKey;
    @NotNull
    private Boolean isFavorite;
    @NotNull
    private Integer lengthInSeconds;
    @NotNull
    private String coverImageURL;
    @NotNull
    private String fileUrl;

    public SongDTO(Long id, String title, String artist, String album, boolean isFavorite,
                   int lengthInSeconds, String coverImageURL, String fileUrl) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.isFavorite = isFavorite;
        this.lengthInSeconds = lengthInSeconds;
        this.coverImageURL = coverImageURL;
        this.fileUrl = fileUrl;
    }
}