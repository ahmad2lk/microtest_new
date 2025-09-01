package com.example.step;

public class StepNotFoundException extends RuntimeException {
    public StepNotFoundException(String  message) {
        super(message);
    }
}
