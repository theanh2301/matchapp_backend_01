package com.example.demo.rest;

import com.example.demo.model.respone.QuestionResponse;
import com.example.demo.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class QuestionApi {
    private final QuestionService questionService;

    @GetMapping("/{lessonId}/questions")
    public List<QuestionResponse> getQuestions(@PathVariable Integer lessonId) {
        return questionService.getQuestionByLessonId(lessonId);
    }


}
