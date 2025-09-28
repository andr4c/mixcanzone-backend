package com.demo.mixcanzonebackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizDTO {
    private Long id;
    private List<QuestionDTO> questions;
}
