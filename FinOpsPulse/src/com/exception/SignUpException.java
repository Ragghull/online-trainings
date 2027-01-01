package com.exception;

// Thrown when sign up fails
// RuntimeException = unchecked, so Java does not force a try-catch
public class SignUpException extends RuntimeException {

        public SignUpException(String message) {
            super(message);   // gives the message to the parent class
        }

}
