package com.radioheaven.radioheaven_backend.history;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListeningHistoryDTO {
    @NotNull
    private Long trackId;
    @NotNull
    private Instant startedAt;
    @NotNull
    private Integer listenedSeconds;
    @NotNull
    private Boolean completed;
}
