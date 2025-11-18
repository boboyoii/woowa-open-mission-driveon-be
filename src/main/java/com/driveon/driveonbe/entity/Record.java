package com.driveon.driveonbe.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
    private LocalDateTime playedAt;

}