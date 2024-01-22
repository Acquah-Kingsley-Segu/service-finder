package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.dto.ErrorResponse;
import com.amalitech.SFNDR.entity.WorkingHour;
import com.amalitech.SFNDR.exception.WorkingHourNotFoundException;
import com.amalitech.SFNDR.payload.WorkingHourRequest;
import com.amalitech.SFNDR.service.WorkingHourService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.amalitech.SFNDR.repository.WorkingHourRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class WorkingHourServiceImpl implements WorkingHourService {

    private final WorkingHourRepository workingHourRepository;

    public WorkingHourServiceImpl(WorkingHourRepository workingHourRepository) {
        this.workingHourRepository = workingHourRepository;
    }

    /**
     * Retrieves the details of a working hour based on the specified ID.
     *
     * @param workingHourId The ID of the working hour to be retrieved.
     * @return The WorkingHour entity with the specified ID.
     * @throws NoSuchElementException If no working hour is found with the specified ID.
     */
    @Override
    public WorkingHour getWorkingHour(Integer workingHourId) {

        WorkingHour workinghours = workingHourRepository.findById(workingHourId)
                .orElseThrow(() -> new NoSuchElementException("No WorkingHour found with ID: " + workingHourId));

        return workinghours;

    }

    /**
     * Creates a new working hour based on the specified ID and request.
     *
     * @param workingHourId       The ID for the new working hour.
     * @param workingHourRequest  The request containing details for the new working hour.
     * @return The created WorkingHour entity.
     * @throws NoSuchElementException If no working hour is found with the specified ID.
     */
    @Override
    public WorkingHour createWorkingHour(Integer workingHourId, WorkingHourRequest workingHourRequest) {
        WorkingHour newWorkingHour = workingHourRepository.findById(workingHourId)
                .orElseThrow(() -> new NoSuchElementException("No WorkingHour found with ID: " + workingHourId));;

        newWorkingHour.setDay(workingHourRequest.getDay());
        newWorkingHour.setStartTime(workingHourRequest.getStartTime());
        newWorkingHour.setEndTime(workingHourRequest.getEndTime());

        workingHourRepository.save(newWorkingHour);

        return newWorkingHour;
    }

    /**
     * Updates the details of a working hour based on the specified ID and request.
     *
     * @param workingHourId       The ID of the working hour to be updated.
     * @param workingHourRequest  The request containing updated details for the working hour.
     * @return The updated WorkingHour entity.
     * @throws WorkingHourNotFoundException If no working hour is found with the specified ID.
     */
    @Override
    public WorkingHour updateWorkingHour(Integer workingHourId, WorkingHourRequest workingHourRequest){
        try {
            WorkingHour currentWorkingHour = workingHourRepository.findById(workingHourId)
                    .orElseThrow(() -> new NoSuchElementException("No WorkingHour found with ID: " + workingHourId));

            currentWorkingHour.setDay(workingHourRequest.getDay());
            currentWorkingHour.setStartTime(workingHourRequest.getStartTime());
            currentWorkingHour.setEndTime(workingHourRequest.getEndTime());

            workingHourRepository.save(currentWorkingHour);

            return currentWorkingHour;
        } catch (NoSuchElementException e) {
            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), e.getMessage());
            throw new WorkingHourNotFoundException(errorResponse);
        }

    }
}
