package com.example.demo.service;

import com.example.demo.entity.Lesson;
import com.example.demo.model.respone.LessonResponse;
import com.example.demo.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;

    public List<LessonResponse> getChaptersBySubjectId(Integer chapterId) {

        List<Lesson> lessons = lessonRepository.findByChapterId(chapterId);

        return lessons.stream().map(l -> new LessonResponse(
                l.getId(),
                l.getLessonName(),
                l.getLessonType(),
                l.getLessonOrder(),
                l.getXpReward()
        )).toList();

    }

}
