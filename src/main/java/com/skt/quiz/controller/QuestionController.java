package com.skt.quiz.controller;

import com.skt.quiz.DTO.QuestionWithoutAnswerDTO;
import com.skt.quiz.service.QuestionService;
import com.skt.quiz.tabel.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @PostMapping("/loadquestions")
    public String loadQuestion(@RequestBody List<Question> question){
        service.loadQuestions(question);
        System.out.println("Questions added");;
        return "Success";
    }

    @GetMapping("/getQuestion")
    public List<QuestionWithoutAnswerDTO> getQuestion(){
        List<QuestionWithoutAnswerDTO> dto = new ArrayList<>();
        List<Question> questions = service.getQuestions();

        for(Question q : questions){
            dto.add(new QuestionWithoutAnswerDTO(
                    q.getId(),
                    q.getQuestionText(),
                    List.of(q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD())));
        }
        return dto;
    }

    @GetMapping("/getCorrectOption/{questionID}")
    public String getCorrectOption(@PathVariable int questionID){
        System.out.println(questionID);
        return service.getCorrectOption(questionID);
    }



}
