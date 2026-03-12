package com.example.demo.rest;

import com.example.demo.model.respone.LessonResponse;
import com.example.demo.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chapters")
@RequiredArgsConstructor
public class LessonApi {
    private final LessonService lessonService;

    @GetMapping("/{chapterId}/lessons")
    public List<LessonResponse> getLessons(@PathVariable Integer chapterId) {

        return lessonService.getChaptersBySubjectId(chapterId);
    }


}
