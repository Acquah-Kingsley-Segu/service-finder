package com.amalitech.SFNDR.payload;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.lang.NonNull;

/**
 * Models the login credentials sent by user
 */
@Data
@AllArgsConstructor
@Builder
public class LoginRequest {
    private String email;
    private String password;
}
