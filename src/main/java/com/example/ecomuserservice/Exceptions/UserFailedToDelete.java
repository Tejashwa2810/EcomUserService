package com.example.ecomuserservice.Exceptions;

public class UserFailedToDelete extends RuntimeException {
    public UserFailedToDelete(String message) {
        super(message);
    }
}
