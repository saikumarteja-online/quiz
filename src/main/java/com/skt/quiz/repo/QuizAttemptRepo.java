package com.skt.quiz.repo;

import com.skt.quiz.tabel.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizAttemptRepo extends JpaRepository<QuizAttempt,Integer> {



}
