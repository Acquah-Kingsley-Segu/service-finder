package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository interface for accessing and managing User entities in the database.
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * Retrieves a user by their email address.
     *
     * @param email The email address of the user
     * @return An Optional containing the user if found, otherwise empty
     */
    Optional<User> findByEmail(String email);
}
