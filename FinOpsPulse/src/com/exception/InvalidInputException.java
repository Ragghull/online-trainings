package com.exception;

// Thrown when the user enters a value that is not allowed
// RuntimeException = unchecked, so Java does not force a try-catch
public class InvalidInputException extends RuntimeException{
    public InvalidInputException(String message) {
        super(message);   // gives the message to the parent class
    }

}
