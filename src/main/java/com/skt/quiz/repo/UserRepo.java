package com.skt.quiz.repo;

import com.skt.quiz.tabel.User;
import com.skt.quiz.tabel.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    @Query("SELECT u.username FROM User u")
    List<String> findAllUsernames();

    List<UserAnswer> findByusernameOrderByIdDesc(String username);

}
