package com.demo.mixcanzonebackend.exceptions;

public class WrongPasswordException extends Exception {

    public static WrongPasswordException createWith() {
        return new WrongPasswordException();
    }

    @Override
    public String getMessage() {
        return "Incorrect password";
    }
}
