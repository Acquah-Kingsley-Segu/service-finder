package com.amalitech.SFNDR.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Data Transfer Object (DTO) representing HTTP status response.
 */
@Data
@Builder
@AllArgsConstructor
public class StatusResponse {
    private Integer code;
    private String message;
}
