package com.example.demo.entity.primarykey;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class FlashcardProgressId implements Serializable {

    private Integer userId;
    private Integer flashcardId;
}
