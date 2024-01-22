package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.WorkingHour;
import com.amalitech.SFNDR.entity.enums.Days;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA repository for the WorkingHour entity.
 * Extends JpaRepository for basic CRUD operations.
 */
@Repository
public interface WorkingHourRepository extends JpaRepository<WorkingHour,Integer> {

    /**
     * Retrieves a WorkingHour by its unique identifier.
     *
     * @param workingHourId The ID of the working hour to be retrieved.
     * @return The WorkingHour with the given ID, or null if not found.
     */
    WorkingHour findById(int workingHourId);

    /**
     * Retrieves an optional WorkingHour by the specified day.
     *
     * @param day The day of the week for the working hour.
     * @return An Optional containing the WorkingHour for the given day, or an empty Optional if none is found.
     */
    Optional<WorkingHour> findByDay(Days day);

}
