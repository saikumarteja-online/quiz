package com.skt.quiz.service;

import com.skt.quiz.repo.QuestionRepo;
import com.skt.quiz.tabel.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo repo;

    public void loadQuestions(List<Question> questions){
        repo.saveAll(questions);
    }

    public List<Question> getQuestions(){

        return repo.findAll();
    }

    public String getCorrectOption(int questionID){

        return repo.getCorrectOption(questionID);
    }
}
