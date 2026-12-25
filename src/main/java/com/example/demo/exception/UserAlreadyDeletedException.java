package com.example.demo.exception;

public class UserAlreadyDeletedException extends RuntimeException
{
    public UserAlreadyDeletedException(String message) {
        super(message);
    }
}
