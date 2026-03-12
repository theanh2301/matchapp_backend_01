package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "user_stats")
public class UserStat {

    @Id
    Integer userId;

    @JsonIgnore
    @MapsId
    @OneToOne
    @JoinColumn(name = "user_id")
    User user;

    Integer totalXP;
    Integer totalLesson;
    Float accuracyPercent;
    Integer streakDays;
    LocalDateTime lastStudyDate;
}
