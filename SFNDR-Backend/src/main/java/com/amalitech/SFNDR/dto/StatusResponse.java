package com.amalitech.SFNDR.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * models status response of a given action
 * send status code of action performed and message to display
 */
@Data
@Builder
@AllArgsConstructor
public class StatusResponse {
    private Integer code;
    private String message;
}
