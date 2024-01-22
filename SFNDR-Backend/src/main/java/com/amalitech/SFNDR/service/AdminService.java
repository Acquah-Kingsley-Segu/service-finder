package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.UserDto;
import com.amalitech.SFNDR.entity.User;
//import com.amalitech.SFNDR.mapper.UserMapper;
import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.SuccessResponse;
import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import com.amalitech.SFNDR.mapper.UserMapper;
import com.amalitech.SFNDR.repository.ProviderRepository;
import com.amalitech.SFNDR.repository.ProviderServiceRepository;
import com.amalitech.SFNDR.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.amalitech.SFNDR.entity.User;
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

    private final ProviderRepository providerRepository;
    private final ProviderServiceRepository serviceRepository;
    private final EmailService emailService;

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
//    public UserDto updateUser(Integer userId, UserDto updatedUserDto) {
//        Optional<User> userOptional = userRepository.findById(userId);
//
//        if (userOptional.isPresent() && updatedUserDto != null) {
//            User existingUser = userOptional.get();
//            userMapper.updateUserFromDto(updatedUserDto, existingUser);
//            userRepository.save(existingUser);
//            return userMapper.toDto(existingUser);
//        } else {
//            throw new RuntimeException("User not found or updatedUserDto is null");
//        }
//    }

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

    /**
     * Retrieves list of all active, inactive, and pending pro applications
     *
     * @return Provider Profiles
     */
    public ResponseEntity<Response> getAllProviders() {
        List<Provider> proAccounts = providerRepository.findAll();

        SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), proAccounts.size() + " account(s) queried");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responseBody.buildResponseBody(proAccounts));
    }

    /**
     * Search for specific pros by name, business name, or service category
     *
     * @param name fullname of provider
     * @param businessName name of provider's registered business
     * @param category service provider renders
     *
     * @return a provider profile or list of provider profiles
     */
    public ResponseEntity<Response> searchForPros(String businessName, ProjectCategories category, String name) {

        List<Provider> providers = serviceRepository.findByFilters(name, businessName, category);
        SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), providers.size() + " providers queried");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responseBody.buildResponseBody(providers));
    }

    /**
     * search provider(S) based on the application status
     *
     * @param value {@link com.amalitech.SFNDR.entity.enums.ProviderStatus} type to search status with
     *
     * @return a provider profile or provider profiles
     */
    public ResponseEntity<Response> getProsByStatus(ProviderStatus value) {
        List<Provider> providers = providerRepository.findByStatus(value);

        SuccessResponse response = new SuccessResponse(HttpStatus.OK.value(), providers.size() + " provider(s) queried");

        return  ResponseEntity.status(HttpStatus.OK)
                .body(response.buildResponseBody(providers));
    }

    /**
     * retrieves a provider profile for review by admin
     *
     * @param providerUuid provider profile to review
     *
     * @return a provider profile to be reviewed
     */
    public ResponseEntity<Response> reviewProApplication(String providerUuid) {
        Provider provider = providerRepository.findByUuid(providerUuid).orElseThrow(() -> new EntityNotFoundException("Provider with uuid(" +
                providerUuid + ") does not exist"));

        if (provider.getStatus() != ProviderStatus.UNDER_REVIEW)
            throw new IllegalArgumentException("Provider with uuid(" +
                    providerUuid + ") has status of " + provider.getStatus() + " instead");

        SuccessResponse response = new SuccessResponse(HttpStatus.OK.value(), "Application info queried successfully");

        return ResponseEntity.status(HttpStatus.OK)
                .body(response.buildResponseBody(provider));
    }

    /**
     * Sets the status of a provider profile as decided by an admin after review
     * Sends an email to provider after decision taken by admin has been set on application
     *
     * @param providerUuid provider profile admin wants or is reviewing
     * @param status decision admin has taken after reviewing a provider profile
     *
     * @return success message
     */
    public ResponseEntity<Response> setProReviewApplicationStatus(String providerUuid, Boolean status) {
        Provider provider = providerRepository.findByUuid(providerUuid).orElseThrow(() -> new EntityNotFoundException("Provider with uuid(" +
                providerUuid + ") does not exist"));
        String emailHeader = "Header of Email";
        String emailBody;

        if (status){
            emailBody = "Application Approved Body";
            provider.setStatus(ProviderStatus.APPROVED);
            providerRepository.save(provider);
        }
        else {
            emailBody = "Application Rejected Body";
            provider.setStatus(ProviderStatus.REJECTED);
            providerRepository.save(provider);
        }

        emailService.sendMail(null, provider.getAccount().getUser().getEmail(), null, emailHeader, emailBody);
        SuccessResponse response = new SuccessResponse(HttpStatus.OK.value(), "Operation successful. Mail sent to party involved.");

        return ResponseEntity.status(HttpStatus.OK)
                .body(response.buildResponseBody(null));
    }

    /**
     * Allows admin suspend an approved provider profile
     *
     * @param providerUuid provider profile to suspend
     *
     * @exception EntityNotFoundException if uuid provided does not identify with a provider
     * @exception IllegalArgumentException if provider has a non-approved application status
     *
     * @return a success response
     */
    public ResponseEntity<Response> suspendPro(String providerUuid) {
        Provider provider = providerRepository.findByUuid(providerUuid).orElseThrow(() -> new EntityNotFoundException("Provider with uuid(" +
                providerUuid + ") does not exist"));

        if (provider.getStatus() == ProviderStatus.APPROVED){
            String emailHeader = "Header of Email";
            String emailBody = "Provider Profile Suspended Body";
            provider.setStatus(ProviderStatus.SUSPENDED);
            providerRepository.save(provider);

            emailService.sendMail(null, provider.getAccount().getUser().getEmail(), null, emailHeader, emailBody);
        }else
            throw new IllegalArgumentException("Provider with a non-approved application status can not be suspended");

        SuccessResponse response = new SuccessResponse(HttpStatus.OK.value(), "Operation successful. Mail sent to party involved.");

        return ResponseEntity.status(HttpStatus.OK)
                .body(response.buildResponseBody( null));
    }
}
