package com.amalitech.SFNDR.exception;


import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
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

     * Handles validation exceptions resulting from method argument validation.
     *
     * @param ex The MethodArgumentNotValidException
     * @return ResponseEntity containing a map of field errors and their error messages
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    /**
     * Handles constraint violation exceptions.
     *
     * @param ex The ConstraintViolationException
     * @return ResponseEntity containing a map of property path and corresponding violation messages
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> handleConstraintViolationException(ConstraintViolationException ex) {
        Map<String, String> errors = new HashMap<>();
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();

        for (ConstraintViolation<?> violation : violations) {
            errors.put(violation.getPropertyPath().toString(), violation.getMessage());
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    /**
     * Handles IllegalArgumentExceptions.
     *
     * @param ex The IllegalArgumentException
     * @return ResponseEntity containing an error message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);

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
