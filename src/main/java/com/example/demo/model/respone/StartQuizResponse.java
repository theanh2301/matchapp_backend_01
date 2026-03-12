package com.example.demo.model.respone;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StartQuizResponse {

    private Integer attemptId;

    private Integer totalQuestions;

    private List<QuestionResponse> questions;

}