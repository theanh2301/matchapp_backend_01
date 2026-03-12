package com.example.demo.entity;

import com.example.demo.entity.primarykey.MatchResultId;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "match_results")
public class MatchResult {

    @EmbeddedId
    MatchResultId id;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @MapsId("gameId")
    @ManyToOne
    @JoinColumn(name = "game_id")
    MatchGame game;

    Integer timeTaken;
    Integer correctPairs;
    Integer totalPairs;
    LocalDateTime playedAt;
}
