package com.amalitech.SFNDR.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

/**
 * Data class representing a status value of the provider.
 * This class is used when setting provider availability.
 *
 */
@Getter
@AllArgsConstructor
@Builder
public class StatusDto {

    boolean status;
}
