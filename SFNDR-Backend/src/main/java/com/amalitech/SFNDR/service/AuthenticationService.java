package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.config.JwtService;
import com.amalitech.SFNDR.entity.Role;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.payload.LoginRequest;
import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.repository.UserRepository;
import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.AuthenticationException;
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

    private final AuthenticationManager authenticationManager;

    /**
     * Registers a new user and logs them into their account was successful
     * @param request data containing user credentials to use for account creation
     * @return a json web token after a successful authentication
     */
    public AuthenticationResponse<Object> register(RegisterRequest request) {
        try{
            validatePassword(request.getPassword());
            validatePhoneNumber(request.getPhoneNumber());
            var user = User.builder()
                    .fullName(request
                            .getFullName())
                    .email(request.getEmail())
                    .password(passwordEncoder
                            .encode((request.getPassword())))
                    .role(Role.USER).uuid(UUID.randomUUID().toString()).phoneNumber(request.getPhoneNumber()).build();
            repository.save(user);
            var jwtToken = jwtService.generateToken(user);
            return AuthenticationResponse
                    .builder()
                    .status("Success")
                    .data(jwtToken)
                    .build();
        } catch (DataIntegrityViolationException e){
            handleDataIntegrityViolationException(e);
            throw e;
        }

    }

    /**
     * Authenticates a user is who they claim they are
     * @param request credentials to use to log into ones account
     * @return a json web token
     */
    public AuthenticationResponse<Object> authenticate(LoginRequest request) {
    try{
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword(),
                        null
                )
        );
    }catch (AuthenticationException exception){
        return AuthenticationResponse
                .builder()
                .status("Error")
                .data(exception.getMessage())
                .build();
    }

        var user = repository.findByEmail(request.getEmail())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse
                .builder()
                .status("Success")
                .data(jwtToken)
                .build();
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
        if (isConstraintViolationForField(ex, "uk_buoitwamy4goeykc8n0r8b5jd")) {
            throw new IllegalArgumentException("Phone number is already registered. Please use a different phone number.");
        } else if (isConstraintViolationForField(ex, "uk_k11y3pdtsrjgy8w9b6q4bjwrx")) {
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