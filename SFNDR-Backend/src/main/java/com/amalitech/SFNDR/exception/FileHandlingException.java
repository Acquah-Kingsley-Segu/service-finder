package com.amalitech.SFNDR.exception;

/**
 * Custom exception class for handling errors related to file handling.
 */
public class FileHandlingException extends RuntimeException {

    /**
     * Constructs a new FileHandlingException with the specified detail message.
     *
     * @param message the detail message.
     */
    public FileHandlingException(String message) {
        super(message);
    }

    /**
     * Constructs a new FileHandlingException with the specified detail message and
     * cause.
     *
     * @param message the detail message.
     * @param cause   the cause
     */
    public FileHandlingException(String message, Throwable cause) {
        super(message, cause);
    }
}
