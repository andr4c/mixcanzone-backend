package com.demo.mixcanzonebackend.exceptions;

public class QuestionNotFoundException extends Exception {
    private final Long id;

    public static QuestionNotFoundException createWith(Long id) {
        return new QuestionNotFoundException(id);
    }

    private QuestionNotFoundException(Long id) {
        this.id = id;
    }

    @Override
    public String getMessage() {
        return "Question with ID '" + id + "' not found";
    }
}
