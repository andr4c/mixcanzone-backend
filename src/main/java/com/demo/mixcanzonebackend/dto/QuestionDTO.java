package com.demo.mixcanzonebackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionDTO {
    private Long id;
    private String question;
    private List<AnswerDTO> answers;
}
