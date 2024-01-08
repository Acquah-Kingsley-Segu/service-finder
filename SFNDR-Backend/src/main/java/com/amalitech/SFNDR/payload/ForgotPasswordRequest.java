package com.amalitech.SFNDR.payload;


import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ForgotPasswordRequest {

        /**
         * The email address associated with the user account for password reset.
         */
        private String email;

}
