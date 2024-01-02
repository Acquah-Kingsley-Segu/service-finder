package com.amalitech.SFNDR.exception;


import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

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
    }

    /** Handles runtime exceptions, including custom exceptions.
     *
     * @param ex The runtime exception to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        if (ex instanceof FileHandlingException) {
            // Handle the custom exception and return an appropriate response
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
        throw ex;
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

    /**
     * Handles MalformedJwtExceptions raised when jwt format is not valid.
     *
     * @param exception The MalformedJwtException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<Map<String, String>> handleMalformedTokenFormat(MalformedJwtException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "Malformed JWT format");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errors);
    }

    /**
     * Handles ExpiredJwtExceptions raised when jwt format is not valid.
     *
     * @param exception The ExpiredJwtException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Map<String, String>> handlesTokenExpiration(ExpiredJwtException exception){
        Map<String, String> errors = new HashMap<>();

        var message = exception.getMessage();
        var time = Math.round(Integer.parseInt(message.substring(message.indexOf("of ") + 3, message.indexOf(" milliseconds"))) / 3.6e+6);


        errors.put("error", "Token expired " + time + " hours ago.");

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errors);
    }

    /**
     * Handles SignatureExceptions raised when jwt format is not valid.
     *
     * @param exception The SignatureException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Map<String, String>> handlesInvalidTokenSignature(SignatureException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "JWT signature mismatch");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errors);
    }

    /**
     * Handles HttpMessageNotReadableExceptions raised when jwt format is not valid.
     *
     * @param exception The HttpMessageNotReadableException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handlesMissingRequestBodyArgument(HttpMessageNotReadableException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "Request body was not passed");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errors);
    }

    /**
     * Handles EntityNotFoundExceptions raised when jwt format is not valid.
     *
     * @param exception The EntityNotFoundException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handlesEntityNotFound(EntityNotFoundException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    /**
     * Handles MethodArgumentTypeMismatchExceptions raised when jwt format is not valid.
     *
     * @param exception The MethodArgumentTypeMismatchException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handlesMismatchArgumentType(MethodArgumentTypeMismatchException exception){
        Map<String, String> errors = new HashMap<>();
        var message = "(" + exception.getName() + ") query parameter has an invalid value";
        errors.put("error", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    /**
     * Handles MissingServletRequestParameterExceptions raised when jwt format is not valid.
     *
     * @param exception The MissingServletRequestParameterException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Object> handlesMissingRequiredParameter(MissingServletRequestParameterException exception){
        Map<String, String> errors = new HashMap<>();
        var message = "(" + exception.getParameterName() + ") query parameter has an invalid value";
        errors.put("error", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
