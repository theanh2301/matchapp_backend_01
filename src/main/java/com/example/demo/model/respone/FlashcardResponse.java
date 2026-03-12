package com.example.demo.model.respone;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FlashcardResponse {

    Integer flashcardId;

    String frontText;

    String backText;

    String hint;

    Boolean isKnown;
}