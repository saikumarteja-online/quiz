package com.skt.quiz.service;



import com.skt.quiz.DTO.AnswerDTO;
import com.skt.quiz.DTO.UserAnswerDTO;
import com.skt.quiz.repo.QuestionRepo;
import com.skt.quiz.repo.QuizAttemptRepo;
import com.skt.quiz.repo.UserAnswerRepo;
import com.skt.quiz.tabel.Question;
import com.skt.quiz.tabel.QuizAttempt;
import com.skt.quiz.tabel.UserAnswer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserAnswerService {

    @Autowired
    private UserAnswerRepo userAnswerRepo;
    @Autowired
    private QuizAttemptRepo quizAttemptRepo;
    @Autowired
    private QuestionRepo questionRepo;

    public int saveUserAnswers(UserAnswerDTO answers){
        int score = 0;

        QuizAttempt attempt = quizAttemptRepo
                .findById(answers.getQuizattemptID())
                .orElseThrow(() -> new RuntimeException("Quiz attempt not found"));

        for (AnswerDTO answerDTO : answers.getAnswers()) {

            Question question = questionRepo.findById(answerDTO.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found"));

            boolean isCorrect = question.getCorrectOption()
                    .equalsIgnoreCase(answerDTO.getSelectedOption());

            if (isCorrect) {
                score++;
            }

            UserAnswer userAnswer = new UserAnswer(); // ✅ NEW OBJECT EACH LOOP
            userAnswer.setQuizAttempt(attempt);
            userAnswer.setQuestion(question);
            userAnswer.setSelectedOption(answerDTO.getSelectedOption());
            userAnswer.setIsCorrect(isCorrect);

            userAnswerRepo.save(userAnswer); // ✅ SAVE INSIDE LOOP
        }

// update total score
        attempt.setScore(score);
        quizAttemptRepo.save(attempt);

        System.out.println("Final Score = " + score);
    return score;
    }

//    UserAnswer ans = new UserAnswer();
//    int score=0;
//    boolean correctOrNot;
//    List<AnswerDTO> selectedAns = answers.getAnswers();
//    Optional<QuizAttempt> opt = quizAttemptRepo.findById(answers.getQuizattemptID());
////        Optional<Question> optQues = questionRepo.findById(answers)
//        if (opt.isPresent()) {
//        QuizAttempt attempt = opt.get();
//        //saving attempt
//        ans.setQuizAttempt(attempt);
//    } else {
//        throw new RuntimeException("Quiz attempt not found");
//    }
//        for(AnswerDTO answerDTO : selectedAns){
//        Optional<Question> optQues = questionRepo.findById(answerDTO.getQuestionId());
//        if(optQues.isPresent()){
//            //saving question
//            ans.setQuestion(optQues.get());
//        }else {
//            throw new RuntimeException("Question not found");
//        }
//        //saving selected options
//        ans.setSelectedOption(answerDTO.getSelectedOption());
//
//        if(questionRepo.getCorrectOption(answerDTO.getQuestionId()).equalsIgnoreCase(answerDTO.getSelectedOption())){
//            correctOrNot= true;
//            score++;
//        }else {
//            correctOrNot=false;
//        }
//        ans.setCorrect(correctOrNot);
//
//    }
//        System.out.print(score);
//        userAnswerRepo.save(ans);

}
