package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.entity.primarykey.MatchResultId;
import com.example.demo.model.request.MatchSubmitRequest;
import com.example.demo.model.respone.MatchCardResponse;
import com.example.demo.model.respone.MatchGameResponse;
import com.example.demo.repository.MatchCardRepository;
import com.example.demo.repository.MatchGameRepository;
import com.example.demo.repository.MatchResultRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchGameService {

    private final UserRepository userRepository;
    private final MatchGameRepository matchGameRepository;
    private final MatchCardRepository matchCardRepository;
    private final MatchResultRepository matchResultRepository;

    public MatchGameResponse getGameByLesson(Integer lessonId){

        MatchGame game = matchGameRepository.findByLessonId(lessonId);

        List<MatchCard> cards = matchCardRepository.findByGameId(game.getId());

        List<MatchCardResponse> cardResponses = cards.stream()
                .map(c -> new MatchCardResponse(
                        c.getId(),
                        c.getCardText(),
                        c.getCardType(),
                        c.getPairKey()
                ))
                .toList();

        return new MatchGameResponse(
                game.getId(),
                game.getGameName(),
                game.getTimeLimit(),
                cardResponses
        );
    }

    public void saveResult(MatchSubmitRequest request){


        User user = userRepository.findById(request.getUserId()).orElseThrow();

        MatchGame game = matchGameRepository.findById(request.getGameId()).orElseThrow();

        MatchResultId id = new MatchResultId(user.getId(), game.getId());
        MatchResult result = new MatchResult();
        result.setId(id);
        result.setUser(user);
        result.setGame(game);
        result.setTimeTaken(request.getTimeTaken());
        result.setCorrectPairs(request.getCorrectPairs());
        result.setTotalPairs(request.getTotalPairs());
        result.setPlayedAt(LocalDateTime.now());

        matchResultRepository.save(result);
    }
}