package com.example.ecomuserservice.Exceptions;

public class UserNotPresentException extends RuntimeException {
    public UserNotPresentException() {
        super("User not present");
    }
}
