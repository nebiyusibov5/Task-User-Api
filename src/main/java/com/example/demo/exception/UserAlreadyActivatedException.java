package com.example.demo.exception;

public class UserAlreadyActivatedException extends RuntimeException {
    public UserAlreadyActivatedException(String message){
        super(message);
    }
}
