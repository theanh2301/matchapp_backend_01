package com.example.demo.entity;

import com.example.demo.entity.primarykey.LessonCompletionId;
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
@Table(name = "lesson_completion")
public class LessonCompletion {

    @EmbeddedId
    LessonCompletionId id;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @MapsId("lessonId")
    @ManyToOne
    @JoinColumn(name = "lesson_id")
    Lesson lesson;

    Boolean completed;
    LocalDateTime completedAt;

}
