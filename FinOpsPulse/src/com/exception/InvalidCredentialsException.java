package com.exception;

// Thrown when the username or password is wrong
// RuntimeException = unchecked, so Java does not force a try-catch
public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException(String message) {
        super(message);   // gives the message to the parent class
    }
    
}
