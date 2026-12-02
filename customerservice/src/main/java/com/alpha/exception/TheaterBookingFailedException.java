package com.alpha.exception;

public class TheaterBookingFailedException
extends RuntimeException {

public TheaterBookingFailedException(String message) {
super(message);
}
}