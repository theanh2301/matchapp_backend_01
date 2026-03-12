package com.example.demo.repository;

import com.example.demo.entity.UserAnswer;
import com.example.demo.entity.primarykey.UserAnswerId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAnswerRepository extends JpaRepository<UserAnswer, UserAnswerId> {

    List<UserAnswer> findByIdAttemptId(Integer attemptId);

}