package com.demo.mixcanzonebackend.dto;

import lombok.Data;

@Data
public class AnswerDTO {
    private Long id;
    private String choice;
    private String answer;
    private String genreTag;
}
