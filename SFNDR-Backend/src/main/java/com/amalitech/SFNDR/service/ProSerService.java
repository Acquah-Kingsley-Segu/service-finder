package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.payload.ServiceCreationRequest;
import org.springframework.http.ResponseEntity;

/**
 * Application allowed logic to
 * {@link com.amalitech.SFNDR.entity.ProviderService ProviderService} resource
 */
public interface ProSerService {

    ResponseEntity<Response> getProAccount();

    ResponseEntity<Response> searchService(String name, String businessName, ProjectCategories category);

    ResponseEntity<Response> getAllServices(String serviceUuid);

    ResponseEntity<Response> createService(ServiceCreationRequest requestBody);

    ResponseEntity<Response> getAllPendingServices();

    ResponseEntity<Response> approveService(String serviceUuid, Boolean status);
}
