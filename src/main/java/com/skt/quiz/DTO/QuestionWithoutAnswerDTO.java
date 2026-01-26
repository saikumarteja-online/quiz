package com.skt.quiz.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class QuestionWithoutAnswerDTO {

    private Long id;
    private String questionText;
    private List<String> options;
}
