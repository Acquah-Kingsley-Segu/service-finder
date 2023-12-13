package com.amalitech.SFNDR.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;

/**
 * GlobalExceptionHandler is a controller advice class that handles exceptions
 * thrown during the processing of HTTP requests globally for the application.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles runtime exceptions, including custom exceptions.
     *
     * @param ex The runtime exception to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        if (ex instanceof FileHandlingException) {
            // Handle the custom exception and return an appropriate response
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        } else {
            // Handle other runtime exceptions (e.g., unexpected issues)
            return new ResponseEntity<>("Error uploading image: Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Handles IOExceptions, typically related to file handling issues.
     *
     * @param ex The IOException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(IOException.class)
    public ResponseEntity<String> handleIOException(IOException ex) {
        // Handle IOException (e.g., if there is an issue with the file)
        return new ResponseEntity<>("Error uploading image: Check selected file", HttpStatus.BAD_REQUEST);
    }
}
