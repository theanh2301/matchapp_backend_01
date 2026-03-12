package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "user_goals")
public class UserGoal {

    @Id
    Integer userId;

    @JsonIgnore
    @MapsId
    @OneToOne
    @JoinColumn(name = "user_id")
    User user;

    Integer dailyXP;
    Integer dailyLesson;
    Integer dailyMinutes;
}
