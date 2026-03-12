package com.example.demo.entity;

import com.example.demo.entity.primarykey.LessonProgressId;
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
@Table(name = "lesson_progress")
public class LessonProgress {

    @EmbeddedId
    LessonProgressId id;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @MapsId("lessonId")
    @ManyToOne
    @JoinColumn(name = "lesson_id")
    Lesson lesson;

    float progressPercent;
    LocalDateTime lastAccessed;

}
