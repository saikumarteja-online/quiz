package com.skt.quiz.controller;

import com.skt.quiz.DTO.AnswerDTO;
import com.skt.quiz.DTO.UserAnswerDTO;
import com.skt.quiz.service.UserAnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserAnswerController {
    @Autowired
    private UserAnswerService userAnswerService;

    @PostMapping("/submit")
    public String submitAnswers(@RequestBody UserAnswerDTO answers){
        System.out.println(answers.getQuizattemptID());
        if (answers.getAnswers() != null) {
            for (AnswerDTO a : answers.getAnswers()) {
                System.out.println("questionId = " + a.getQuestionId());
            }
        }
       int score =  userAnswerService.saveUserAnswers(answers);
        return "Answer submitted"+" Ur score is "+score;
    }
}
