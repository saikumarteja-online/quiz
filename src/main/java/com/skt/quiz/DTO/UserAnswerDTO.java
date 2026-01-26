package com.skt.quiz.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAnswerDTO {

    private Integer quizattemptID;
    private List<AnswerDTO> answers;
}
