package com.driveon.driveonbe.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RecordRankingResponseDto {
    private String playerName;
    private Integer distance;
    private LocalDateTime playedAt;
}
