package com.alpha.exception;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TheaterAlreadyExistsWithContactException.class)
    public ResponseEntity<ResponseStructure<String>> handleDuplicateContact(
            TheaterAlreadyExistsWithContactException exception) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage("Theater already exists with this contact number");
        response.setData(exception.getMessage());

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(TheaterNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleTheaterNotFound(
            TheaterNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<ResponseStructure<String>> handleMovieAlreadyExists(
            MovieAlreadyExistsException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(MovieNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleMovieNotFound(
    		MovieNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(ShowAlreadyExistsException.class)
    public ResponseEntity<ResponseStructure<String>> handleShowAlreadyExists(
            ShowAlreadyExistsException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(ShowNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleShowNotFound(
            ShowNotFoundException ex) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(ex.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
  
    @ExceptionHandler(SeatNotAvailableException.class)
    public ResponseEntity<ResponseStructure<String>> handleSeatNotAvailable(
            SeatNotAvailableException e) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(e.getMessage());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
}