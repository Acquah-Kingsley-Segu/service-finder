package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.payload.RegisterRequest;
import com.amalitech.SFNDR.service.AuthenticationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
public class SecurityIntegrationTest {



    @Mock
    private AuthenticationService authenticationService;

    @InjectMocks
    private SecurityIntegrationTest securityIntegrationTest;

    @Autowired
    private MockMvc mockMvc;
    @Test
    void testSignup() throws Exception {

        RegisterRequest userDto = RegisterRequest.builder()
                .fullName("John Doe")
                .phoneNumber("0545952178")
                .email("john.doe@example.com")
                .password("241testPassword11")
                .build();

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/auth/register")
                        .contentType("application/json")
                        .content("{\"fullName\":\"John Doe\",\"phoneNumber\":\"0545952178\",\"email\":\"john.doe@example.com\",\"password\":\"241testPassword11\"}"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.token").exists());


    }
}
