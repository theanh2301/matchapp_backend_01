package com.example.demo.repository;

import com.example.demo.entity.FlashcardProgress;
import com.example.demo.entity.primarykey.FlashcardProgressId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardProgressRepository extends JpaRepository<FlashcardProgress, FlashcardProgressId> {
}