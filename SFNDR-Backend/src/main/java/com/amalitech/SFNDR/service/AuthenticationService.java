package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.config.JwtService;
import com.amalitech.SFNDR.dto.ErrorResponse;
import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.SuccessResponse;
import com.amalitech.SFNDR.entity.UserAccount;
import com.amalitech.SFNDR.entity.enums.Role;
import com.amalitech.SFNDR.dto.UserResponse;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.payload.LoginRequest;
import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.repository.UserRepository;
import com.amalitech.SFNDR.util.GeneralSystemValidation;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.AuthenticationException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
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
    private final GeneralSystemValidation authValidation;

    /**
     * Registers a new user and logs them into their account was successful
     * @param request data containing user credentials to use for account creation
     * @return a json web token after a successful authentication
     */
    public ResponseEntity<Response> register(RegisterRequest request) {
        try{
            authValidation.validatePassword(request.getPassword());
            authValidation.validatePhoneNumber(request.getPhoneNumber());
            authValidation.validateEmail(request.getEmail());

            var user = User.builder()
                    .fullName(request
                            .getFullName())
                    .email(request.getEmail())
                    .password(passwordEncoder
                            .encode((request.getPassword())))
                    .role(Role.USER)
                    .uuid(UUID.randomUUID().toString()).
                    phoneNumber(request.getPhoneNumber())
                    .createdAt(LocalDateTime.now())
                    .build();

            repository.save(user);


            var userAccount = UserAccount.builder()
                    .user(user)
                    .isProvider(false)  // Set the appropriate value
                    .IDVerified(false)  // Set the appropriate value
                    .build();

            user.setUserAccount(userAccount);

            repository.save(user);

            var jwtToken = jwtService.generateToken(user);

            SuccessResponse responseBody = new SuccessResponse(HttpStatus.CREATED.value(), "User was created successfully");

            var userResponse = UserResponse
                    .builder()
                    .uuid(user.getUuid())
                    .email(user.getEmail())
                    .fullName(user.getFullName())
                    .phoneNumber(user.getPhoneNumber())
                    .build();

            Map<String, Object> data = new HashMap<>();
            data.put("user", userResponse);
            data.put("token", jwtToken);

            return ResponseEntity.status(responseBody.getStatus().getCode()).body(responseBody.buildResponseBody(data));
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
    public ResponseEntity<Response> authenticate(LoginRequest request) {
        authValidation.validateEmail(request.getEmail());
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword(),
                            null
                    )
            );
        }catch (AuthenticationException exception){

            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.UNAUTHORIZED.value(), "No user found");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse.displayError());
        }

            var user = repository.findByEmail(request.getEmail())
                    .orElseThrow();

            var jwtToken = jwtService.generateToken(user);

            SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), "Authenticated Successfully");

            var userResponse = UserResponse
                    .builder()
                    .uuid(user.getUuid())
                    .fullName(user.getFullName())
                    .phoneNumber(user.getPhoneNumber())
                    .email(user.getEmail())
                    .build();

            Map<String, Object> data = new HashMap<>();
            data.put("user", userResponse);
            data.put("token", jwtToken);

            return ResponseEntity.status(responseBody.getStatus().getCode()).body(responseBody.buildResponseBody(data));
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