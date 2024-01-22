package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.payload.*;
import com.amalitech.SFNDR.service.EmailService;
import com.amalitech.SFNDR.service.UserAccountService;
import com.amalitech.SFNDR.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Principal;

/**
 * UserController handles HTTP requests related to user operations.
 *
 * @RestController Indicates that this class is a Spring MVC controller, handling HTTP requests.
 * @RequestMapping("/api/v1/users") Maps the controller's request handling methods to the "/api/v1/users" path.
 * @RequiredArgsConstructor Lombok annotation that generates a constructor with required fields.
 */
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserAccountService userAccountService;

    /**
     * The UserService dependency for managing user-related operations.
     */
    private final UserService userService;

    /**
     * The EmailService dependency for sending emails.
     */
    private final EmailService emailService;

    /**
     * Handles HTTP PATCH requests for changing the password of the currently logged-in user.
     *
     * @param request          The ChangePasswordRequest object containing old and new passwords.
     * @param connectedUser    The Principal object representing the currently connected user.
     * @return ResponseEntity with a success status if the password is changed successfully.
     */
    @PatchMapping
    public ResponseEntity<?> changePassword(
            @RequestBody ChangePasswordRequest request,
            Principal connectedUser
    ) {
        userService.changePassword(request, connectedUser);
        return ResponseEntity.ok().build();
    }

    /**
     * Handles HTTP POST requests for initiating the password reset process.
     *
     * @param request The ForgotPasswordRequest object containing the user's email for password reset.
     * @return ResponseEntity with a success status if the password reset process is initiated successfully.
     */
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody ForgotPasswordRequest request
    ) {
        // Generate reset token and send reset email
        String token = userService.generateResetToken(request);
        emailService.sendMail(null, request.getEmail(), new String[0], "Password reset", "Click on the link to reset your password. Your token is: " + token);

        return ResponseEntity.ok().build();
    }

    /**
     * Handles HTTP GET requests for validating a password reset token and retrieving user information.
     *
     * @param token The token used for password reset validation.
     * @return ResponseEntity with user information if the token is valid; otherwise, a bad request with an error message.
     */
    @GetMapping("/password-reset/{token}")
    public ResponseEntity<?> validateTokenAndGetUser(@PathVariable String token) {
        try {
            // Validate token and retrieve user information
            User user = userService.validateResetToken(token);
            String message = "This is a token for " + user.getFullName() + " to reset their password.";
            return ResponseEntity.ok().body(message);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Handles HTTP POST requests for resetting the user's password using a valid token.
     *
     * @param token                  The token used for password reset validation.
     * @param resetPasswordRequest  The ResetPasswordRequest object containing the new password.
     * @return ResponseEntity with a success status if the password is reset successfully; otherwise, a bad request with an error message.
     */
    @PostMapping("/password-reset/{token}/reset")
    public ResponseEntity<?> resetPassword(@PathVariable String token, @RequestBody ResetPasswordRequest resetPasswordRequest) {
        try {
            // Validate token, update user password, and invalidate the token
            User user = userService.validateResetToken(token);
            userService.updateUserPassword(user, resetPasswordRequest.getNewPassword());
            userService.invalidateResetToken(token);

            return ResponseEntity.ok().body("Password reset successfully");
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/create/pro")
    public ResponseEntity<Response> createProAccount(@RequestParam String accountUuid, @ModelAttribute ProviderCreationRequest providerDetails) throws IOException {
        return userAccountService.registerAsPro(accountUuid, providerDetails);
    }

}
