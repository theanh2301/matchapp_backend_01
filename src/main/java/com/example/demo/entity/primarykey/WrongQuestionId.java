package com.example.demo.entity.primarykey;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class WrongQuestionId implements Serializable {
    private Integer userId;
    private Integer questionId;
}
