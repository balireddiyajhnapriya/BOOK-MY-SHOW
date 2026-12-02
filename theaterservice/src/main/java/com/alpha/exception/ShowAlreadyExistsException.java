package com.alpha.exception;

public class ShowAlreadyExistsException extends RuntimeException {

    public ShowAlreadyExistsException(String message) {
        super(message);
    }
}