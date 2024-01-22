package com.amalitech.SFNDR.exception;

import com.amalitech.SFNDR.dto.ErrorResponse;

/**
 * Custom runtime exception thrown when working hours are not found.
 * Extends {@link RuntimeException}.
 *
 */
public class WorkingHourNotFoundException extends RuntimeException {

    private final ErrorResponse errorResponse;

    /**
     * Constructs a WorkingHourNotFoundException with the provided ErrorResponse.
     *
     * @param errorResponse The ErrorResponse containing details about the exception.
     */
    public WorkingHourNotFoundException( ErrorResponse errorResponse) {
        super(errorResponse.getStatus().getMessage().toString());
        this.errorResponse = errorResponse;
    }

    /**
     * Gets the ErrorResponse associated with the exception.
     *
     * @return The ErrorResponse containing details about the exception.
     */
    public ErrorResponse getErrorResponse() {
        return errorResponse;
    }
}
