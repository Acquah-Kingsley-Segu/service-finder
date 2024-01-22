package com.amalitech.SFNDR.exception;


import com.amalitech.SFNDR.dto.ErrorResponse;
import com.amalitech.SFNDR.dto.Response;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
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
    public ResponseEntity<Response> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles constraint violation exceptions.
     *
     * @param ex The ConstraintViolationException
     * @return ResponseEntity containing a map of property path and corresponding violation messages
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Response> handleConstraintViolationException(ConstraintViolationException ex) {
        Map<String, String> errors = new HashMap<>();
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();

        for (ConstraintViolation<?> violation : violations) {
            errors.put(violation.getPropertyPath().toString(), violation.getMessage());
        }

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles IllegalArgumentExceptions.
     *
     * @param ex The IllegalArgumentException
     * @return ResponseEntity containing an error message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Response> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> errors = new HashMap<>();
        errors.put("error", ex.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /** Handles runtime exceptions, including custom exceptions.
     *
     * @param ex The runtime exception to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Response> handleRuntimeException(RuntimeException ex) {
        ErrorResponse errorResponse;
        if (ex instanceof FileHandlingException) {
            // Handle the custom exception and return an appropriate response

            errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
            return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
        }
        errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Handles IOExceptions, typically related to file handling issues.
     *
     * @param ex The IOException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(IOException.class)
    public ResponseEntity<Response> handleIOException(IOException ex) {
        // Handle IOException (e.g., if there is an issue with the file)

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Error uploading image: Check selected file");
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);

    }

    /**
     * Handles MalformedJwtExceptions raised when jwt format is not valid.
     *
     * @param exception The MalformedJwtException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<Response> handleMalformedTokenFormat(MalformedJwtException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "Malformed JWT format");

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles ExpiredJwtExceptions raised when jwt format is not valid.
     *
     * @param exception The ExpiredJwtException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Response> handlesTokenExpiration(ExpiredJwtException exception){
        Map<String, String> errors = new HashMap<>();

        var message = exception.getMessage();
        var time = Math.round(Integer.parseInt(message.substring(message.indexOf("of ") + 3, message.indexOf(" milliseconds"))) / 3.6e+6);


        errors.put("error", "Token expired " + time + " hours ago.");

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles SignatureExceptions raised when jwt format is not valid.
     *
     * @param exception The SignatureException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Response> handlesInvalidTokenSignature(SignatureException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", "JWT signature mismatch");

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles HttpMessageNotReadableExceptions raised when jwt format is not valid.
     *
     * @param exception The HttpMessageNotReadableException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */


    /**
     * Handles EntityNotFoundExceptions raised when jwt format is not valid.
     *
     * @param exception The EntityNotFoundException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Response> handlesEntityNotFound(EntityNotFoundException exception){
        Map<String, String> errors = new HashMap<>();
        errors.put("error", exception.getMessage());

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles MethodArgumentTypeMismatchExceptions raised when jwt format is not valid.
     *
     * @param exception The MethodArgumentTypeMismatchException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Response> handlesMismatchArgumentType(MethodArgumentTypeMismatchException exception){
        Map<String, String> errors = new HashMap<>();
        var message = "(" + exception.getName() + ") query parameter has an invalid value";
        errors.put("error", message);

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles MissingServletRequestParameterExceptions raised when jwt format is not valid.
     *
     * @param exception The MissingServletRequestParameterException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Response> handlesMissingRequiredParameter(MissingServletRequestParameterException exception){
        Map<String, String> errors = new HashMap<>();
        var message = "(" + exception.getParameterName() + ") query parameter has an invalid value";
        errors.put("error", message);

        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), errors);
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }

    /**
     * Handles AccessDeniedExceptions raised when user is not permitted to access a resource.
     *
     * @param exception The AccessDeniedExceptions to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Response> handleAccessDeniedException(AccessDeniedException exception){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), exception.getMessage());
        return ResponseEntity.status(errorResponse.getStatus().getCode()).body(errorResponse);
    }
  
    /**
     * Handles WorkingHourExceptions raised when the providers working hours is not found.
     *
     * @param ex The WorkingHourNotFoundException to be handled.
     * @return ResponseEntity containing an error message and HTTP status.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleWorkingHourNotFoundException(Exception ex) {
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);

    }
}
