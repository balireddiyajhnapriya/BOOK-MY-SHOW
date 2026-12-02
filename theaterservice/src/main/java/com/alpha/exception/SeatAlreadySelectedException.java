package com.alpha.exception;

public class SeatAlreadySelectedException extends RuntimeException {

    public SeatAlreadySelectedException(String message) {
        super(message);
    }
}
