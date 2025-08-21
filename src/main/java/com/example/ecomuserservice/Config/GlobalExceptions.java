package com.example.ecomuserservice.Config;


import com.example.ecomuserservice.Exceptions.UserAlreadyPresent;
import com.example.ecomuserservice.Exceptions.UserFailedToDelete;
import com.example.ecomuserservice.Exceptions.UserNotPresentException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptions {

    @ExceptionHandler(UserNotPresentException.class)
    public ResponseEntity<String> handleUserNotPresentException(UserNotPresentException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyPresent.class)
    public ResponseEntity<String> handleUserAlreadyPresent(UserAlreadyPresent e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserFailedToDelete.class)
    public ResponseEntity<String> handleUserFailedToDelete(UserFailedToDelete e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.EXPECTATION_FAILED);
    }
}
