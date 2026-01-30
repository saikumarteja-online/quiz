package com.skt.quiz.DTO;

import com.skt.quiz.tabel.Question;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuizResultDTO {

    private Long questionId;
    private String questionText;
    private String selectedOption;
    private String correctOption;
}
