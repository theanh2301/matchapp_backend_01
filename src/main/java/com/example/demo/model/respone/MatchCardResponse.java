package com.example.demo.model.respone;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatchCardResponse {

    private Integer cardId;
    private String cardText;
    private String cardType;
    private String pairKey;

}