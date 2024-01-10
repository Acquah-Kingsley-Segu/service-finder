package com.amalitech.SFNDR.dto;

/**
 * Data Transfer Object (DTO) representing an unsuccessful request response
 */
public class ErrorResponse extends Response{

    /**
     * builds the status content at instantiation
     * @param statusCode HTTP status code
     * @param statusMessage Message
     */
    public ErrorResponse(int statusCode, Object statusMessage) {
        super(statusCode, statusMessage);
    }

    /**
     * return the response instance
     * @return {@link com.amalitech.SFNDR.dto.Response} instance
     */
    public Response displayError(){
        return this;
    }
}
