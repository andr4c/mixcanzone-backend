package com.demo.mixcanzonebackend.exceptions;

public class QuizNotFoundException extends Exception {
    private final Long id;

    public static QuizNotFoundException createWith(Long id) {
        return new QuizNotFoundException(id);
    }

    private QuizNotFoundException(Long id) {
        this.id = id;
    }

    @Override
    public String getMessage() {
        return "Quiz with ID '" + id + "' not found";
    }

}
