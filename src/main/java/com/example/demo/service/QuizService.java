package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.entity.primarykey.UserAnswerId;
import com.example.demo.model.request.SubmitAnswerRequest;
import com.example.demo.model.request.SubmitQuizRequest;
import com.example.demo.model.respone.AnswerResponse;
import com.example.demo.model.respone.QuestionResponse;
import com.example.demo.model.respone.QuizResultResponse;
import com.example.demo.model.respone.StartQuizResponse;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuestionRepository questionRepository;

    private final AnswerRepository answerRepository;

    private final QuizAttemptRepository quizAttemptRepository;

    private final UserAnswerRepository userAnswerRepository;

    private final UserRepository userRepository;

    private final LessonRepository lessonRepository;

    public StartQuizResponse startQuiz(Integer userId, Integer lessonId) {

        User user = userRepository.findById(userId).orElseThrow();

        Lesson lesson = lessonRepository.findById(lessonId).orElseThrow();

        QuizAttempt attempt = new QuizAttempt();

        attempt.setUser(user);
        attempt.setLesson(lesson);
        attempt.setStartAt(LocalDateTime.now());

        quizAttemptRepository.save(attempt);

        List<Question> questions = questionRepository.findByLessonId(lessonId);

        List<QuestionResponse> questionResponses = new ArrayList<>();

        for (Question q : questions) {

            List<Answer> answers = answerRepository.findByQuestionId(q.getId());

            List<AnswerResponse> answerResponses = new ArrayList<>();

            for (Answer a : answers) {

                AnswerResponse ar = new AnswerResponse();

                ar.setAnswerId(a.getId());
                ar.setContent(a.getContent());
                ar.setCorrect(a.isCorrect());

                answerResponses.add(ar);
            }

            QuestionResponse qr = new QuestionResponse();

            qr.setId(q.getId());
            qr.setContent(q.getContent());
            qr.setAnswers(answerResponses);

            questionResponses.add(qr);
        }

        StartQuizResponse response = new StartQuizResponse();

        response.setAttemptId(attempt.getId());
        response.setTotalQuestions(questionResponses.size());
        response.setQuestions(questionResponses);

        return response;
    }

    public QuizResultResponse submitQuiz(SubmitQuizRequest request) {

        int score = 0;

        for (SubmitAnswerRequest ans : request.getAnswers()) {

            Answer answer = answerRepository.findById(ans.getAnswerId()).orElseThrow();

            UserAnswer ua = new UserAnswer();

            UserAnswerId id = new UserAnswerId();

            id.setAttemptId(request.getAttemptId());
            id.setQuestionId(ans.getQuestionId());

            ua.setId(id);
            ua.setCorrect(answer.isCorrect());
            ua.setAnsweredAt(LocalDateTime.now());

            userAnswerRepository.save(ua);

            if (answer.isCorrect()) {
                score++;
            }
        }

        QuizAttempt attempt = quizAttemptRepository.findById(request.getAttemptId()).orElseThrow();

        attempt.setScore(score);
        attempt.setFinishAt(LocalDateTime.now());

        quizAttemptRepository.save(attempt);

        QuizResultResponse result = new QuizResultResponse();

        result.setScore(score);
        result.setTotalQuestions(request.getAnswers().size());

        return result;
    }
}