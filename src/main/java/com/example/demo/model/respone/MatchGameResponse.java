package com.example.demo.model.respone;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatchGameResponse {

    private Integer gameId;
    private String gameName;
    private Integer timeLimit;
    private List<MatchCardResponse> cards;

}