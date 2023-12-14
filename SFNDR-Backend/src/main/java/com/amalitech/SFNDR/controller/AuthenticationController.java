package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.amalitech.SFNDR.service.AuthenticationService;
import jakarta.validation.executable.ValidateOnExecution;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller class for handling authentication-related endpoints.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    @Autowired
    private final AuthenticationService service;

    /**
     * Handles the registration endpoint.
     *
     * @param request The RegisterRequest containing registration information
     * @return ResponseEntity containing the AuthenticationResponse
     */
    @PostMapping("/register")
    @Validated
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody RegisterRequest request
    ){
        return ResponseEntity.ok(service.register(request));
    }}
