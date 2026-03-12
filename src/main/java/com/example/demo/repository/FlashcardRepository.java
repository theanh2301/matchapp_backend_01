package com.example.demo.repository;

import com.example.demo.entity.Flashcard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FlashcardRepository extends JpaRepository<Flashcard, Integer> {

    List<Flashcard> findByLessonId(Integer lessonId);

    @Query("""
            SELECT f FROM Flashcard f
            LEFT JOIN FlashcardProgress fp
            ON f.id = fp.flashcard.id
            AND fp.user.id = :userId
            WHERE f.lesson.id = :lessonId
            AND (fp.isKnown = false OR fp.isKnown IS NULL)
            """)
    List<Flashcard> findUnknownFlashcards(Integer lessonId, Integer userId);
}