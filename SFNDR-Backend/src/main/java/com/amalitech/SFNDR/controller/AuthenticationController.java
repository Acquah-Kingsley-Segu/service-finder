package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.payload.LoginRequest;
import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.amalitech.SFNDR.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller class for managing account creation and authentication
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService service;


    /**
     * Handles the registration endpoint
     *
     * @param request user details for account creation
     * @return JWT generated for user
     */
    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse<Object>> register(
            @RequestBody RegisterRequest request
    ){
        return ResponseEntity.ok(service.register(request));
    }

    /**
     * account authentication and log in
     * @param request login credentials
     * @return JWT generated
     */
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse<Object>> authenticate(@RequestBody LoginRequest request)
    {
        return service.authenticate(request);
    }
}
