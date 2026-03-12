package com.example.demo.rest;

import com.example.demo.model.request.MatchSubmitRequest;
import com.example.demo.model.respone.MatchGameResponse;
import com.example.demo.service.MatchGameService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/match")
@RequiredArgsConstructor
public class MatchGameApi {

    private final MatchGameService matchGameService;

    @GetMapping("/lesson/{lessonId}")
    public MatchGameResponse getGameByLesson(@PathVariable Integer lessonId){
        return matchGameService.getGameByLesson(lessonId);
    }

    @PostMapping("/submit")
    public void submitGame(@RequestBody MatchSubmitRequest request){
        matchGameService.saveResult(request);
    }
}