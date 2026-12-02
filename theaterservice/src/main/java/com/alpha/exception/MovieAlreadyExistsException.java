package com.alpha.exception;

public class MovieAlreadyExistsException extends RuntimeException {

    public MovieAlreadyExistsException() {
        super("Movie already exists with this title");
    }
}