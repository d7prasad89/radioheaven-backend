package com.radioheaven.radioheaven_backend.sermon;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SermonDTO {
    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String preacher;
    @NotBlank
    private String category;
    private String description;
    @NotNull
    private Integer durationSeconds;
    private String coverImageUrl;
    private String audioUrl;
    private Boolean featured;
}
