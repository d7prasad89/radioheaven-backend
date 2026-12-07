package com.radioheaven.radioheaven_backend.artist;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArtistDTO {
    private Long id;
    @NotBlank
    private String name;
    private String biography;
    private String imageUrl;
    private Boolean featured;
}
