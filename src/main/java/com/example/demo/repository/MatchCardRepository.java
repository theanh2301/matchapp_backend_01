package com.example.demo.repository;

import com.example.demo.entity.MatchCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchCardRepository extends JpaRepository<MatchCard,Integer> {

    List<MatchCard> findByGameId(Integer gameId);

}