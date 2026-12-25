package com.example.demo.exception;

public class TaskAlreadyDeletedException extends RuntimeException{
    public TaskAlreadyDeletedException(String message) {
        super(message);
    }
}
