package com.demo.mixcanzonebackend.exceptions;

public class UserAlreadyExistsException extends Exception {
    private final String username;
    private final String email;

    public static UserAlreadyExistsException createWithUsername(String username) {
        return new UserAlreadyExistsException(username, "Username '" + username + "' already in use");
    }

    public static UserAlreadyExistsException createWithEmail(String email) {
        return new UserAlreadyExistsException(null, "Email '" + email + "' already in use");
    }

    private UserAlreadyExistsException(String username, String message) {
        super(message);
        this.username = username;
        this.email = null;
    }
}
