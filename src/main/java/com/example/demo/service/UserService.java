package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.entity.UserGoal;
import com.example.demo.entity.UserStat;
import com.example.demo.exception.BadRequestException;
import com.example.demo.model.request.LoginRequest;
import com.example.demo.model.request.RegisterRequest;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();


    public void register(RegisterRequest registerRequest) {
        Optional<User> existingUser = userRepository.findByEmail(registerRequest.getEmail());
        if (existingUser.isPresent()) {
            throw new BadRequestException("Email already in use");
        }

        if (!Objects.equals(
                registerRequest.getPassword(),
                registerRequest.getConfirmPassword()
        )) {
            throw new BadRequestException("Passwords do not match");
        }

        User user = User.builder()
                .email(registerRequest.getEmail())
                .fullName(registerRequest.getFullName())
                .password(bCryptPasswordEncoder.encode(registerRequest.getPassword()))
                .createdAt(LocalDateTime.now())
                .isPremium(false)
                .build();

        UserStat stat = UserStat.builder()
                .totalXP(0)
                .totalLesson(0)
                .accuracyPercent(0f)
                .streakDays(0)
                .lastStudyDate(LocalDateTime.now())
                .build();

        UserGoal goal = UserGoal.builder()
                .dailyMinutes(30)
                .dailyXP(10)
                .dailyLesson(2)
                .build();

        stat.setUser(user);
        goal.setUser(user);

        user.setGoal(goal);
        user.setStat(stat);
        userRepository.save(user);
    }

    public User login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new BadRequestException("Email not found"));

        if (!bCryptPasswordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Password is incorrect");
        }
        return user;
    }

}
