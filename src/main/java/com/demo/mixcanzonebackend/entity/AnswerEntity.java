package com.demo.mixcanzonebackend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "quiz_answers")
public class AnswerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String choice;
    private String answer;

    @Column(name = "genre_tag")
    private String genreTag;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "question_id")
    private QuestionEntity question;
}
