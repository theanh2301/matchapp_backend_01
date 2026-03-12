package com.example.demo.service;

import com.example.demo.entity.Question;
import com.example.demo.model.respone.QuestionResponse;
import com.example.demo.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;

    public List<QuestionResponse> getQuestionByLessonId(Integer lessonId) {

        List<Question> questions = questionRepository.findByLessonId(lessonId);

        return questions.stream().map(q -> {

            QuestionResponse qr = new QuestionResponse();
            qr.setId(q.getId());
            qr.setContent(q.getContent());

            return qr;

        }).toList();

    }
}
