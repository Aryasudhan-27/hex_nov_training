package com.exception;

public class InvalidCredentialsException extends RuntimeException {
        public InvalidCredentialsException(String message)
        {
            super(message);
        }

        //this is custom exception, where we can use it for our purpose.
    }
