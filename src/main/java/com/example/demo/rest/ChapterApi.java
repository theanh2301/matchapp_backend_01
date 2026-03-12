package com.example.demo.rest;

import com.example.demo.model.respone.ChapterResponse;
import com.example.demo.service.ChapterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class ChapterApi {
    private final ChapterService chapterService;

    @GetMapping("/{subjectId}/chapters")
    public List<ChapterResponse> getChapters(@PathVariable Integer subjectId) {

        return chapterService.getChaptersBySubjectId(subjectId);
    }
}
