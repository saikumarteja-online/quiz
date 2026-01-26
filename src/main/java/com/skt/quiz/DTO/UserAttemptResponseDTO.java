package com.skt.quiz.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAttemptResponseDTO {

    private String username;
    private Long quizattemptID;
}
