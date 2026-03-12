package com.example.demo.rest;

import com.example.demo.model.request.SubmitQuizRequest;
import com.example.demo.model.respone.QuizResultResponse;
import com.example.demo.model.respone.StartQuizResponse;
import com.example.demo.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quiz")
@RequiredArgsConstructor
public class QuizApi {

    private final QuizService quizService;

    @PostMapping("/start")
    public StartQuizResponse startQuiz(@RequestParam Integer userId, @RequestParam Integer lessonId){
        return quizService.startQuiz(userId, lessonId);
    }

    /*@PostMapping("/start")
    public StartQuizResponse startQuiz(@RequestBody StartQuizRequest request){
        return quizService.startQuiz(request.getUserId(), request.getLessonId());
    }*/

    @PostMapping("/submit")
    public QuizResultResponse submitQuiz(@RequestBody SubmitQuizRequest request){
        return quizService.submitQuiz(request);
    }
}
