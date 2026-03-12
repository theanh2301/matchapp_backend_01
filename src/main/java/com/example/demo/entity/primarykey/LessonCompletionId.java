package com.example.demo.entity.primarykey;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class LessonCompletionId implements Serializable {

    private Integer userId;
    private Integer lessonId;

}