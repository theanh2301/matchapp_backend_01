package com.example.demo.service;

import com.example.demo.entity.Subject;
import com.example.demo.model.respone.SubjectResponse;
import com.example.demo.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public List<SubjectResponse> getAllSubjects() {

        List<Subject> subjects = subjectRepository.findAll();

        return subjects.stream()
                .map(s -> new SubjectResponse(
                        s.getId(),
                        s.getSubjectName(),
                        s.getIcon(),
                        s.getColor()
                ))
                .toList();
    }
}
