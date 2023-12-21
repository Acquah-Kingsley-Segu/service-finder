package com.amalitech.SFNDR.entity;

import org.apache.http.HttpStatus;

/**
 * Generic ApiResponse class for encapsulating the result of an API operation.
 *
 */
public class ApiResponse{


    private int status;
    private String data;
    private String message;
    /**
     * Constructs an `ApiResponse` object with the specified parameters.
     *
     * @param status  The HTTP status code of the API response.
     * @param data    The data payload of the API response.
     * @param message The descriptive message of the API response.
     */
    public ApiResponse(int status, String data, String message) {
        this.status = status;
        this.data = data;
        this.message = message;
    }

    /**
     * Retrieves the HTTP status code of the API response.
     *
     * @return The HTTP status code.
     */
    public int getStatus() {
        return status;
    }

    /**
     * Sets the HTTP status code of the API response.
     *
     * @param status The new HTTP status code to set.
     */
    public void setStatus(int status) {
        this.status = status;
    }

    /**
     * Retrieves the data payload of the API response.
     *
     * @return The data payload as a string.
     */
    public String getData() {
        return data;
    }

    /**
     * Sets the data payload of the API response.
     *
     * @param data The new data payload to set.
     */


    public void setData(String data) {
        this.data = data;
    }
    /**
     * Retrieves the descriptive message of the API response.
     *
     * @return The descriptive message as a string.
     */

    public String getMessage() {
        return message;
    }

    /**
     * Sets the descriptive message of the API response.
     *
     * @param message The new descriptive message to set.
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
