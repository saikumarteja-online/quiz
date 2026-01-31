package com.skt.quiz.service;

import com.skt.quiz.DTO.QuizResultDTO;
import com.skt.quiz.repo.UserAnswerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizResultService {

    private final UserAnswerRepo userAnswerRepository;

    public List<QuizResultDTO> getQuizResult(Long quizAttemptId) {
        return userAnswerRepository.getReviewRaw(quizAttemptId);
    }
}

