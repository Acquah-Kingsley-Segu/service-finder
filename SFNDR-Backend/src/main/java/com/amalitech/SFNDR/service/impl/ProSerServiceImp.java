package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.SuccessResponse;
import com.amalitech.SFNDR.entity.ProviderService;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.payload.ServiceCreationRequest;
import com.amalitech.SFNDR.repository.ProviderServiceRepository;
import com.amalitech.SFNDR.service.ProSerService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of {@link com.amalitech.SFNDR.entity.ProviderService ProviderService}
 * allowed business logic
 */
@Service
@RequiredArgsConstructor
public class ProSerServiceImp implements ProSerService {
    private final ProviderServiceRepository serviceRepository;

    @Override
    public ResponseEntity<Response> getProAccount() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(null);
    }

    /**
     * Searches for a service based on filters or no filters
     *
     * @param name name of provider
     * @param businessName name of provider's business
     * @param category name of category
     *
     * @return null
     */
    @Override
    public ResponseEntity<Response> searchService(String name, String businessName, ProjectCategories category) {

        /* TODO 1: Point where search functionality pertaining service logic are created */

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(null);
    }

    /**
     * Gets all services or a service if an id is passed
     *
     * @param serviceUuid service id passed
     * @return list of all {@link com.amalitech.SFNDR.entity.ProviderService ProviderService}
     * records or a single record
     *
     * @exception EntityNotFoundException if no service with the specified exist
     */
    @Override
    public ResponseEntity<Response> getAllServices(String serviceUuid) {
        Object data;
        String message;

        if (serviceUuid == null){
            data = serviceRepository.findAll();
            message = ((List<?>) data).size() + " services queried";
        }else {
            data = serviceRepository.findByUuid(serviceUuid).orElseThrow(() -> new EntityNotFoundException("Service with id " + serviceUuid + " does not exist."));
            message = "1 service queried.";
        }

        SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), message);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responseBody.buildResponseBody(data));
    }

    /**
     * Allow provider create a new service they
     *
     * @param requestBody request body containing the service to be created information
     * @return service created
     * @exception AccessDeniedException if user trying to create a service is not a provider
     */
    @Override
    public ResponseEntity<Response> createService(ServiceCreationRequest requestBody) {
        ProviderService serviceCreated;

        /* TODO 2: This is where the code to allow a provider create addition services will be housed */

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(null);
    }

    /**
     * All services awaiting approval by an admin
     *
     * @return list of all not approved services
     */
    @Override
    public ResponseEntity<Response> getAllPendingServices() {
        String message;
        List<ProviderService> pendingServices = serviceRepository.findByApprovedStatus(false);

        if (!pendingServices.isEmpty())
            message = pendingServices.size() + " pending services queried";
        else
            message = "No pending service(s)";

        SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), message);

        return ResponseEntity.status(HttpStatus.OK)
                .body(responseBody.buildResponseBody(pendingServices));
    }

    /**
     * Allow admin modify the approval status of a service
     *
     * @param serviceUuid id of service
     * @param status status to set service approval state to
     * @return service updated
     * @exception EntityNotFoundException if no service with the specified exist
     *
     */
    @Override
    public ResponseEntity<Response> approveService(String serviceUuid, Boolean status) {
        ProviderService pendingService = serviceRepository.findByUuid(serviceUuid).orElseThrow(() -> new EntityNotFoundException("Service with id " +
                serviceUuid + " does not exist."));

        pendingService.setApprovedStatus(status);
        serviceRepository.save(pendingService);

        /* TODO 3: send mail to user depending on approval or disapproval of service */

        SuccessResponse responseBody = new SuccessResponse(HttpStatus.CREATED.value(), "Service status changed successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseBody);
    }
}
