package com.skt.quiz.service;

import com.skt.quiz.repo.QuizAttemptRepo;
import com.skt.quiz.repo.UserAnswerRepo;
import com.skt.quiz.repo.UserRepo;
import com.skt.quiz.tabel.QuizAttempt;
import com.skt.quiz.tabel.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private QuizAttemptRepo quizAttemptRepo;
    @Autowired
    private UserAnswerRepo userAnswerRepo;

    public boolean userExists(String username) {
        return userRepo.existsByUsername(username);
    }

    public User createUser(String username) {
        User user = new User();
        user.setUsername(username);
       return userRepo.save(user);
//        QuizAttempt attempt = new QuizAttempt();
//        attempt.setUser(userRepo.findByUsername(username).orElse(user));
//        attempt.setScore(0);
//        attempt.setAttemptTime(LocalDateTime.now());
//
//        quizAttemptRepo.save(attempt);

    }

    public List<String> getallusers() {
        return userRepo.findAllUsernames();
    }

//    public long getUserLastestAttempt(String username){
//        List<UserAnswer> userAnswer = repo.findByusernameOrderByIdDesc(username);
//        return userAnswer.getFirst().getQuizAttempt().getId();
//    }
public QuizAttempt startQuiz(String username) {

    // 1. Find or create user
    User user = userRepo.findByUsername(username)
            .orElseGet(() -> {
                User u = new User();
                u.setUsername(username);
                return userRepo.save(u);
            });

    // 2. ALWAYS create a new attempt
    QuizAttempt attempt = new QuizAttempt();
    attempt.setUser(user);
    attempt.setScore(0);
    attempt.setAttemptTime(LocalDateTime.now());

    return quizAttemptRepo.save(attempt);
}


//public List<ReviewAnswersDTO> reviewAnswer(int quizAttemptID){
//    List<ReviewAnswersDTO> ans = new ArrayList<>();
//    int i=0;
//    List<UserAnswer> userAnswer  =  userAnswerRepo.getquizAttempt(quizAttemptID);
//    for(UserAnswer ua : userAnswer){
//        ans.get(i).setQuestion(userAnswer.get(i).getQuestion());
//    }
//
//}
}
