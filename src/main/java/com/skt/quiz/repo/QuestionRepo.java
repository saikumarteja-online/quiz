package com.skt.quiz.repo;

import com.skt.quiz.tabel.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer> {

    @Query("SELECT q.correctOption FROM Question q WHERE q.id = :questionID")
    String getCorrectOption(int questionID);

}
