package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.config.JwtService;
import com.amalitech.SFNDR.entity.Role;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.repository.UserRepository;
import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

/**
 * Service class for handling user authentication-related operations.
 */
@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository repository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new user and generates an authentication token.
     *
     * @param request The registration request containing user details
     * @return AuthenticationResponse containing the generated authentication token
     */
    public AuthenticationResponse register(RegisterRequest request) {
        try {
            validatePassword(request.getPassword());
            validatePhoneNumber(request.getPhoneNumber());
            var user = User.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role(Role.USER)
                    .uuid(UUID.randomUUID().toString())
                    .phoneNumber(request.getPhoneNumber())
                    .build();
            repository.save(user);
            var jwtToken = jwtService.generateToken(user);
            return AuthenticationResponse.builder().token(jwtToken).build();
        } catch (DataIntegrityViolationException e) {
            handleDataIntegrityViolationException(e);
            throw e; // Re-throw the exception after handling specific cases
        }
    }

    /**
     * Validates the password complexity.
     *
     * @param password The password to validate
     */
    private void validatePassword(String password) {
        if (password.length() < 8 || !password.matches("^(?=.*[0-9])(?=.*[a-zA-Z]).*$")) {
            throw new IllegalArgumentException("Invalid password. Password must be at least 8 characters long and contain both letters and numbers.");
        }
    }

    /**
     * Validates the format and validity of the phone number.
     *
     * @param phoneNumber The phone number to validate
     */
    private void validatePhoneNumber(String phoneNumber) {
        PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance();
        try {
            Phonenumber.PhoneNumber parsedPhoneNumber = phoneNumberUtil.parse(phoneNumber, "GH");
            if (!phoneNumberUtil.isValidNumber(parsedPhoneNumber)) {
                throw new IllegalArgumentException("Invalid phone number.");
            }
        } catch (NumberParseException e) {
            throw new IllegalArgumentException("Invalid phone number format.");
        }
    }

    /**
     * Handles specific cases of DataIntegrityViolationException, such as duplicate email or phone number.
     *
     * @param ex The DataIntegrityViolationException to handle
     */
    private void handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        if (isConstraintViolationForField(ex, "phone_number")) {
            throw new IllegalArgumentException("Phone number is already registered. Please use a different phone number.");
        } else if (isConstraintViolationForField(ex, "email")) {
            throw new IllegalArgumentException("Email address is already registered. Please use a different email address.");
        }
    }

    /**
     * Checks if a DataIntegrityViolationException is caused by a specific field constraint violation.
     *
     * @param ex        The DataIntegrityViolationException
     * @param fieldName The name of the field
     * @return True if the exception is caused by a constraint violation for the specified field
     */
    private boolean isConstraintViolationForField(DataIntegrityViolationException ex, String fieldName) {
        return ex.getCause() != null &&
                ex.getCause() instanceof ConstraintViolationException &&
                Objects.requireNonNull(((ConstraintViolationException) ex.getCause()).getConstraintName()).contains(fieldName);
    }
}
