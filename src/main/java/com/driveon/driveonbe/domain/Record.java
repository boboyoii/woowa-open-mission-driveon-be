package com.driveon.driveonbe.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "records", schema = "driveon")
public class Record {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "player_name", nullable = false, length = 50)
    private String playerName;

    @Column(name = "distance", nullable = false)
    private Integer distance;

    @Column(name = "played_at")
    private Instant playedAt;

}