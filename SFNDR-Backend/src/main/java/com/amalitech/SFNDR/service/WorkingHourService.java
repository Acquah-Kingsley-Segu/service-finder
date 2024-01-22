package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.entity.WorkingHour;
import com.amalitech.SFNDR.payload.WorkingHourRequest;

/**
 * Service interface for managing working hours.
 */
public interface WorkingHourService {

    /**
     * Gets a WorkingHour by its unique identifier for a provider.
     *
     * @param workingHourId The ID of the working hour to be retrieved.
     * @return The WorkingHour with the given ID, or null if not found.
     */
    WorkingHour getWorkingHour(Integer workingHourId);

    /**
     * Creates a new  WorkingHour for a provider.
     *
     * @param workingHourId      The ID for the new working hour.
     * @param workingHourRequest The request containing details for the new working hour.
     * @return The created WorkingHour.
     */
    WorkingHour createWorkingHour(Integer workingHourId,WorkingHourRequest workingHourRequest);

    /**
     * Updates an existing WorkingHour for a provider.
     *
     * @param workingHourId      The ID of the working hour to be updated.
     * @param workingHourRequest The request containing updated details for the working hour.
     * @return The updated WorkingHour.
     */
    WorkingHour updateWorkingHour(Integer workingHourId, WorkingHourRequest workingHourRequest);
}
