package com.amalitech.SFNDR.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuration class for defining security-related settings in the application.
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {



    private final AuthenticationProvider authenticationProvider;
    private final JWTFilter jwtAuthFilter;

    /**
     * Configures the security filter chain for the application.
     *
     * @param http The HttpSecurity object to configure security settings
     * @return A SecurityFilterChain instance
     * @throws Exception If an error occurs during configuration
     */

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http

                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(authorizeHttpRequests ->
                        authorizeHttpRequests
                                .requestMatchers("/api/v1/auth/**", "/api/v1/**").permitAll()
                                .anyRequest().authenticated())
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }

    @Bean
    ApplicationListener<AuthenticationSuccessEvent> successLogger(){
        return event -> System.out.println("User Logged in: " + event.getAuthentication().getName() + " " + event.getAuthentication().getDetails() + event.getAuthentication().getCredentials() + event.getAuthentication().getPrincipal());
    }

}
