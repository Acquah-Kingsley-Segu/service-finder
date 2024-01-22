package com.amalitech.SFNDR.payload;

import com.amalitech.SFNDR.entity.enums.Days;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

/**
 * Payload Data class representing a request to define working hours.
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WorkingHourRequest {
    private Days day;
    private LocalTime startTime;
    private LocalTime endTime;
}
