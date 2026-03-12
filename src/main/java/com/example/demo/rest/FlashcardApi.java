package com.example.demo.rest;

import com.example.demo.model.request.FlashcardProgressRequest;
import com.example.demo.model.respone.FlashcardResponse;
import com.example.demo.service.FlashcardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FlashcardApi {

    private final FlashcardService service;

    @GetMapping("/lessons/{lessonId}/flashcards")
    public List<FlashcardResponse> getFlashcards(@PathVariable Integer lessonId, @RequestParam Integer userId) {
        return service.getFlashcard(lessonId, userId);
    }

    @PostMapping("/flashcards/{flashcardId}/progress")
    public void updateFlashcardProgress(@PathVariable Integer flashcardId, @RequestBody FlashcardProgressRequest request) {
        service.updateProgress(flashcardId, request);
    }

    @GetMapping("/lessons/{lessonId}/flashcards/unknown")
    public List<FlashcardResponse> getUnknownFlashcards(@PathVariable Integer lessonId, @RequestParam Integer userId) {

        return service.getUnknownFlashcards(lessonId, userId);
    }

    @GetMapping("/lessons/{lessonId}/flashcards/completed")
    public Map<String, Boolean> isLessonCompleted(@PathVariable Integer lessonId, @RequestParam Integer userId) {

        boolean completed = service.isLessonCompleted(lessonId, userId);

        return Map.of("completed", completed);
    }

}
