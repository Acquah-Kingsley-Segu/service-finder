package com.amalitech.SFNDR.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Payload class representing a registration request.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    /**
     * The full name of the user being registered.
     */
    private String fullName;

    /**
     * The phone number of the user being registered.
     */
    private String phoneNumber;

    /**
     * The email address of the user being registered.
     */
    private String email;

    /**
     * The password for the user being registered.
     */
    private String password;
}
