package com.example.demo.service;

import com.example.demo.entity.Flashcard;
import com.example.demo.entity.FlashcardProgress;
import com.example.demo.entity.User;
import com.example.demo.entity.primarykey.FlashcardProgressId;
import com.example.demo.model.request.FlashcardProgressRequest;
import com.example.demo.model.respone.FlashcardResponse;
import com.example.demo.repository.FlashcardProgressRepository;
import com.example.demo.repository.FlashcardRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlashcardService {
    private final FlashcardRepository flashcardRepository;

    private final FlashcardProgressRepository progressRepository;

    private final UserRepository userRepository;

    public List<FlashcardResponse> getFlashcard(Integer lessonId, Integer userId) {
         List<Flashcard> flashcards = flashcardRepository.findByLessonId(lessonId);

         return flashcards.stream().map(f -> {

             FlashcardProgressId id = new FlashcardProgressId(userId, f.getId());

             Boolean isKnown = progressRepository.findById(id)
                     .map(FlashcardProgress::isKnown)
                     .orElse(false);

             return new FlashcardResponse(
                     f.getId(),
                     f.getFrontText(),
                     f.getBackText(),
                     f.getHint(),
                     isKnown
             );

         }).toList();
    }

    public void updateProgress(Integer flashcardId, FlashcardProgressRequest request) {

        Flashcard flashcard = flashcardRepository.findById(flashcardId).orElseThrow();

        User user = userRepository.findById(request.getUserId()).orElseThrow();

        FlashcardProgressId id = new FlashcardProgressId(request.getUserId(), flashcardId);

        FlashcardProgress progress = new FlashcardProgress();
        progress.setId(id);
        progress.setUser(user);
        progress.setFlashcard(flashcard);
        progress.setKnown(request.getIsKnown());
        progress.setLastReviewed(LocalDateTime.now());

        progressRepository.save(progress);
    }

    public List<FlashcardResponse> getUnknownFlashcards(Integer lessonId, Integer userId){

        List<Flashcard> flashcards = flashcardRepository.findUnknownFlashcards(lessonId,userId);

        return flashcards.stream().map(f -> {
            FlashcardResponse dto = new FlashcardResponse();
            dto.setFlashcardId(f.getId());
            dto.setFrontText(f.getFrontText());
            dto.setBackText(f.getBackText());
            dto.setHint(f.getHint());
            return dto;
        }).toList();
    }

    public Boolean isLessonCompleted(Integer lessonId, Integer userId){

        List<Flashcard> flashcards =
                flashcardRepository.findUnknownFlashcards(lessonId, userId);

        return flashcards.isEmpty();
    }
}
