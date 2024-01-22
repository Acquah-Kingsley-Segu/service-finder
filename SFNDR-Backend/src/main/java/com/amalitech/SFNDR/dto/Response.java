package com.amalitech.SFNDR.dto;

import lombok.*;

/**
 * Data Transfer Object (DTO) representing the response structure of application.
 */

@Getter
@NoArgsConstructor
public abstract class Response {
    private Status status;
    private ResponseBody<Object> response;

    /**
     * takes builds the status content at instantiation
     * @param statusCode HTTP status code
     * @param statusMessage Message
     */
    public Response(int statusCode, Object statusMessage){
        this.buildStatus(statusCode, statusMessage);
    }

    /**
     * Class representing a response status information
     */
    @Builder
    @Getter
    @Setter
    public static class Status {
        private int code;
        private Object message;
    }

    /**
     * Response data
     * @param <T> type of response data
     */
    @Builder
    @Getter
    @Setter
    private static class ResponseBody<T>{
        private T data;
    }

    /**
     * builds the status information of a given request
     * @param statusCode HTTP status code
     * @param statusMessage Message
     */
    protected void buildStatus(int statusCode, Object statusMessage){
        this.status = Status.builder()
                .code(statusCode)
                .message(statusMessage)
                .build();
    }

    /**
     * builds the response data
     * @param data data to pass as response
     * @param <T> type of data
     */
    protected <T>  void buildData(T data){
        this.response = ResponseBody.builder()
                .data(data)
                .build();
    }

}
