package com.example.demo.entity;

import com.example.demo.entity.primarykey.WrongQuestionId;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "wrong_questions")
public class WrongQuestion {

    @EmbeddedId
    WrongQuestionId id;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @MapsId("questionId")
    @ManyToOne
    @JoinColumn(name = "question_id")
    Question question;

    Integer wrongCount;
    LocalDateTime lastWrongAt;
}
