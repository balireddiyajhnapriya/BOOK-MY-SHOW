package com.alpha.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ResponseStructure<String>> handleCustomerException(
            CustomerAlreadyExistsException exception) {

        ResponseStructure<String> response = new ResponseStructure<>();

        response.setStatuscode(HttpStatus.CONFLICT.value());
        response.setMessage(exception.getMessage());
        response.setData(null);

        return new ResponseEntity<>(
                response, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleCustomerNotFound(
            CustomerNotFoundException exception) {

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.NOT_FOUND.value());
        response.setMessage(exception.getMessage());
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
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<String>> handleValidationException(
            MethodArgumentNotValidException ex) {

        ResponseStructure<String> structure = new ResponseStructure<>();

        structure.setStatuscode(HttpStatus.BAD_REQUEST.value());
        structure.setMessage("Validation Failed");
        structure.setData(ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage());

        return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
    }
}