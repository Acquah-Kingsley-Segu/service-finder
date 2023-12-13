package com.amalitech.SFNDR.entity;

/**
 * Generic ApiResponse class for encapsulating the result of an API operation.
 *
 * @param <T> The type of data that the ApiResponse encapsulates.
 */
public class ApiResponse<T> {

    private String status;
    private T data;

    /**
     * Constructs an ApiResponse with the given status and data.
     *
     * @param status The status of the API operation (e.g., "success" or "error").
     * @param data   The data associated with the operation.
     */
    public ApiResponse(String status, T data) {
        this.status = status;
        this.data = data;
    }

    /**
     * Gets the status of the API operation.
     *
     * @return The status string.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of the API operation.
     *
     * @param status The status string.
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets the data associated with the API operation.
     *
     * @return The data of type T.
     */
    public T getData() {
        return data;
    }

    /**
     * Sets the data associated with the API operation.
     *
     * @param data The data of type T.
     */
    public void setData(T data) {
        this.data = data;
    }
}
