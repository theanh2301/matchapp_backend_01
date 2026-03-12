package com.example.demo.entity;

import com.example.demo.entity.primarykey.FlashcardProgressId;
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
@Table(name = "flashcard_progress")
public class FlashcardProgress {

    @EmbeddedId
    FlashcardProgressId id;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @MapsId("flashcardId")
    @ManyToOne
    @JoinColumn(name = "flashcard_id")
    Flashcard flashcard;

    boolean isKnown;
    LocalDateTime lastReviewed;
}


