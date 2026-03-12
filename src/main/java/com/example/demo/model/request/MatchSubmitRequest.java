package com.example.demo.model.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MatchSubmitRequest {

    private Integer userId;
    private Integer gameId;
    private Integer timeTaken;
    private Integer correctPairs;
    private Integer totalPairs;

}