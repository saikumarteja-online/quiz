package com.skt.quiz.repo;

import com.skt.quiz.DTO.QuizResultDTO;
import com.skt.quiz.tabel.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAnswerRepo extends JpaRepository<UserAnswer,Long> {

    @Query("""
    SELECT new com.skt.quiz.DTO.QuizResultDTO(
        q.id,
        q.questionText,
        ua.selectedOption,
        q.correctOption
    )
    FROM UserAnswer ua
    JOIN ua.question q
    WHERE ua.quizAttempt.id = :attemptId
""")
    List<QuizResultDTO> getReviewRaw(@Param("attemptId") Long attemptId);

}
