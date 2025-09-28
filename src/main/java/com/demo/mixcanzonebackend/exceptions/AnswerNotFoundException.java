package com.demo.mixcanzonebackend.exceptions;

public class AnswerNotFoundException extends Exception {
    private final Long id;

    public static AnswerNotFoundException createWith(Long id) {
        return new AnswerNotFoundException(id);
    }

    private AnswerNotFoundException(Long id) {
        this.id = id;
    }

    @Override
    public String getMessage() {
        return "Answer with ID '" + id + "' not found";
    }

}
