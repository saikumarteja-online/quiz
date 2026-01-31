package com.skt.quiz.controller;


import com.skt.quiz.DTO.QuizResultDTO;
import com.skt.quiz.DTO.UserAttemptResponseDTO;
import com.skt.quiz.repo.UserAnswerRepo;
import com.skt.quiz.service.QuizResultService;
import com.skt.quiz.service.UserService;
import com.skt.quiz.tabel.QuizAttempt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService service;
    @Autowired
    private QuizResultService quizResultService;
//    private UserAnswerService answerService;

    @GetMapping("/checkuser/{username}")
    public String checkUser(@PathVariable String username) {


        if (service.userExists(username)) {
            return "User found ";
        }

        service.createUser(username);
        return "User created";
    }


    @GetMapping("/getallusers")
    public List<String> getuser(){
        return service.getallusers();
    }


    @GetMapping("/quiz/start/{username}")
    public UserAttemptResponseDTO startQuiz(@PathVariable String username) {

        QuizAttempt attempt = service.startQuiz(username);

        return new UserAttemptResponseDTO(
                attempt.getUser().getUsername(),
                attempt.getId()
        );
    }

    @GetMapping("/quiz-attempt/{id}/result")
    public ResponseEntity<List<QuizResultDTO>> getQuizResult(
            @PathVariable Long id) {


        return ResponseEntity.ok(quizResultService.getQuizResult(id));
    }


}
