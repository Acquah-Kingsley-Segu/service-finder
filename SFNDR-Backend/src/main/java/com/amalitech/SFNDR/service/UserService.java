package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.entity.PasswordResetToken;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.payload.ChangePasswordRequest;
import com.amalitech.SFNDR.payload.ForgotPasswordRequest;
import com.amalitech.SFNDR.repository.UserAccountRepository;
import com.amalitech.SFNDR.repository.TokenRepository;
import com.amalitech.SFNDR.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * UserService handles business logic related to user operations, including password management and token generation.
 *
 * @Service Indicates that this class is a Spring service component.
 * @RequiredArgsConstructor Lombok annotation that generates a constructor with required fields.
 */
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserAccountRepository accountRepository;

    /**
     * The PasswordEncoder for encoding and validating passwords.
     */
    private final PasswordEncoder passwordEncoder;

    /**
     * The UserRepository for accessing and managing User entities in the database.
     */
    private final UserRepository userRepository;

    /**
     * The TokenRepository for accessing and managing Token entities in the database.
     */
    private final TokenRepository tokenRepository;

    /**
     * Changes the password for the currently connected user.
     *
     * @param request       The ChangePasswordRequest object containing current, new, and confirmation passwords.
     * @param connectedUser The Principal object representing the currently connected user.
     * @throws IllegalStateException If the current password is incorrect, new password is invalid, or confirmation password does not match.
     */
    public void changePassword(ChangePasswordRequest request, Principal connectedUser) {
        User user = (User) ((UsernamePasswordAuthenticationToken) connectedUser).getPrincipal();

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new IllegalStateException("Wrong password");
        }

        validatePassword(request.getNewPassword());

        if (!request.getNewPassword().equals(request.getConfirmationPassword())) {
            throw new IllegalStateException("Passwords do not match");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    /**
     * Validates the provided password against predefined criteria.
     *
     * @param password The password to be validated.
     * @throws IllegalArgumentException If the password does not meet the specified criteria.
     */
    private void validatePassword(String password) {
        if (password.length() < 8 || !password.matches("^(?=.*[0-9])(?=.*[a-zA-Z]).*$")) {
            throw new IllegalArgumentException("Invalid password. Password must be at least 8 characters long and contain both letters and numbers.");
        }
    }

    /**
     * Generates a new token, associates it with the user, and saves it in the database.
     *
     * @param user The user for whom the token is generated.
     * @return The generated Token entity.
     */
    private PasswordResetToken generateAndSaveToken(User user) {
        String newToken = UUID.randomUUID().toString();
        LocalDateTime expiryDate = LocalDateTime.now().plusHours(1);

        PasswordResetToken token = PasswordResetToken.builder()
                .token(newToken)
                .user(user)
                .expiryDate(expiryDate)
                .used(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        tokenRepository.save(token);

        return token;
    }

    /**
     * Generates a reset token for the user associated with the provided email.
     *
     * @param request The ForgotPasswordRequest object containing the user's email.
     * @return The generated reset token value.
     * @throws IllegalStateException If the user associated with the email is not found.
     */
    public String generateResetToken(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalStateException("User not found"));

        PasswordResetToken token = generateAndSaveToken(user);

        return token.getToken();
    }

    /**
     * Validates a reset token, checks its expiration and usage status, and returns the associated user.
     *
     * @param token The reset token to be validated.
     * @return The User entity associated with the valid reset token.
     * @throws IllegalArgumentException If the token is invalid, already used, or expired.
     */
    public User validateResetToken(String token) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));

        if (resetToken.isUsed()) {
            throw new IllegalStateException("Token has already been used");
        }

        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Token has expired");
        }

        return resetToken.getUser();
    }

    /**
     * Invalidates a reset token by marking it as used in the database.
     *
     * @param token The reset token to be invalidated.
     * @throws IllegalArgumentException If the token is invalid.
     */
    public void invalidateResetToken(String token) {
        PasswordResetToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));

        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
    }

    /**
     * Updates the user's password after validating and encoding the new password.
     *
     * @param user        The User entity for whom the password is updated.
     * @param newPassword The new password to be set.
     * @throws IllegalArgumentException If the new password does not meet the specified criteria.
     */
    public void updateUserPassword(User user, String newPassword) {
        validatePassword(newPassword);

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}