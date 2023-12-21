package com.amalitech.SFNDR.exception;

/**
 * Custom exception class for handling errors related to file handling.
 * This exception class includes information such as a descriptive message, HTTP status code,
 *  error type, and the path associated with the file handling error.
 */

public class FileHandlingException extends RuntimeException {

    private final String message;
    private final int status;
    private final String error;
    private final String path;
    /**
     * Constructs a `FileHandlingException` object with custom parameters.
     *
     * @param message The descriptive message of the exception.
     * @param status  The HTTP status code associated with the exception.
     * @param error   The error type associated with the exception.
     * @param path    The path associated with the file handling error.
     */
    public FileHandlingException(String message, int status, String error, String path) {
        this.message = message;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getPath() {
        return path;
    }


    /**
     * Constructs a default `FileHandlingException` object with a predefined message and default parameters.
     */
    public FileHandlingException(String message) {
        this("Valid Image is required", 400, "Bad Request", "/UploadImage");
    }
}
