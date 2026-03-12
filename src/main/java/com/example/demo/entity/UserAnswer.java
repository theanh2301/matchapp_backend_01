package com.example.demo.entity;

import com.example.demo.entity.primarykey.UserAnswerId;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "user_answers")
public class UserAnswer {

    @EmbeddedId
    UserAnswerId id;

    @MapsId("attemptId")
    @ManyToOne
    @JoinColumn(name = "attempt_id")
    QuizAttempt attempt;

    @MapsId("questionId")
    @ManyToOne
    @JoinColumn(name = "question_id")
    Question question;

    @ManyToOne
    @JoinColumn(name = "answer_id")
    Answer answer;

    boolean isCorrect;
    LocalDateTime answeredAt;

}
