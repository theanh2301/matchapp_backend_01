package com.example.demo.service;

import com.example.demo.entity.Chapter;
import com.example.demo.model.respone.ChapterResponse;
import com.example.demo.repository.ChapterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChapterService {
    private final ChapterRepository chapterRepository;

    public List<ChapterResponse> getChaptersBySubjectId(Integer subjectId) {

        List<Chapter> chapters = chapterRepository.findBySubjectId(subjectId);

        return chapters.stream().map(c -> new ChapterResponse(
                c.getId(),
                c.getChapterName(),
                c.getChapterOrder()
        )).toList();

    }

}
