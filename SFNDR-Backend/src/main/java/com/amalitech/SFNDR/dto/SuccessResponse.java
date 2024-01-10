package com.amalitech.SFNDR.dto;

import lombok.Getter;

/**
 * Data Transfer Object (DTO) representing a successful request response
 */

@Getter
public class SuccessResponse extends Response {

    /**
     * builds the status content at instantiation
     * @param statusCode HTTP status code
     * @param statusMessage Message
     */
    public SuccessResponse(int statusCode, String statusMessage){
        super(statusCode, statusMessage);
    }

    /**
     * builds the data to be sent into the response class
     *
     * @param responseData data to send as response
     * @return @return {@link com.amalitech.SFNDR.dto.Response} instance
     * @param <T> type of data to be built
     */
    public <T> Response buildResponseBody(T responseData){
        this.buildData(responseData);
        return this;
    }

}