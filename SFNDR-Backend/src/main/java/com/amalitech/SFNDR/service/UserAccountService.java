package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.payload.ProviderCreationRequest;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

/**
 * Application allowed logic to the {@link com.amalitech.SFNDR.entity.UserAccount UserAccount} resource
 */
public interface UserAccountService {
    ResponseEntity<Response> registerAsPro(String uuid, ProviderCreationRequest serviceDetails) throws IOException;
}
