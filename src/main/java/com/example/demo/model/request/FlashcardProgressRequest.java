package com.example.demo.model.request;

import lombok.*;

@Getter
@Setter
public class FlashcardProgressRequest {

    Integer userId;

    Boolean isKnown;
}