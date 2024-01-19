package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.UserDto;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.mapper.UserMapper;
import com.amalitech.SFNDR.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class that provides various operations related to user management for an admin.
 */
@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    /**
     * Deletes a user with the specified ID.
     * @param userId The ID of the user to be deleted.
     * @return True if the user is successfully deleted, false otherwise.
     */
    public boolean deleteUser(Integer userId) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isPresent()) {
            userRepository.delete(userOptional.get());
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retrieves a user by their UUID.
     * @param uuid The UUID of the user.
     * @return The user with the specified UUID.
     */
    public User getUserByUuid(String uuid) {
        return userRepository.findByUuid(uuid);
    }

    /**
     * Retrieves a user by their ID.
     * @param id The ID of the user.
     * @return The user with the specified ID or null if not found.
     */
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    /**
     * Retrieves a list of all users.
     * @return List of all users in the system.
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Updates user information based on the provided UserDto.
     * @param userId         The ID of the user to be updated.
     * @param updatedUserDto The updated user information.
     * @return The updated UserDto after the operation.
     * @throws RuntimeException if the user is not found or updatedUserDto is null.
     */
    public UserDto updateUser(Integer userId, UserDto updatedUserDto) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isPresent() && updatedUserDto != null) {
            User existingUser = userOptional.get();
            userMapper.updateUserFromDto(updatedUserDto, existingUser);
            userRepository.save(existingUser);
            return userMapper.toDto(existingUser);
        } else {
            throw new RuntimeException("User not found or updatedUserDto is null");
        }
    }

    /**
     * Activates a user account.
     * @param userId The ID of the user to be activated.
     * @return True if the user is successfully activated, false otherwise.
     */
    public boolean activateUser(Integer userId) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setAccountLocked(false);
            userRepository.save(user);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Suspends a user account.
     * @param userId The ID of the user to be suspended.
     * @return True if the user is successfully suspended, false otherwise.
     */
    public boolean suspendUser(Integer userId) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setAccountLocked(true);
            userRepository.save(user);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retrieves a user by their email address.
     * @param email The email address of the user.
     * @return The user with the specified email address or null if not found.
     */
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    /**
     * Retrieves a list of active users.
     * @return List of users with verified status set to true.
     */
    public List<User> getActiveUsers() {
        return userRepository.findByVerifiedTrue();
    }

    /**
     * Retrieves a list of inactive users.
     * @return List of users with verified status set to false.
     */
    public List<User> getInactiveUsers() {
        return userRepository.findByVerifiedFalse();
    }

    /**
     * Retrieves a list of suspended users.
     * @return List of users with locked accounts.
     */
    public List<User> getSuspendedUsers() {
        return userRepository.findByAccountLockedTrue();
    }

    /**
     * Retrieves a list of non-suspended users.
     * @return List of users with unlocked accounts.
     */
    public List<User> getNonSuspendedUsers() {
        return userRepository.findByAccountLockedFalse();
    }
}
