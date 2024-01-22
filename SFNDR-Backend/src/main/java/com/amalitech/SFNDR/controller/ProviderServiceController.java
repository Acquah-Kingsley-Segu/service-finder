package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.payload.ServiceCreationRequest;
import com.amalitech.SFNDR.service.ProSerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints to allow api-users get access to allowed business logic on the
 * {@link com.amalitech.SFNDR.entity.ProviderService ProviderService} database table
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/service")
public class ProviderServiceController {

    private final ProSerService proSerService;

    @GetMapping("")
    public ResponseEntity<Response> getAllServicesOrService(@RequestParam(required = false) String service_uuid){
        return proSerService.getAllServices(service_uuid);
    }

    @GetMapping("/pending")
    public ResponseEntity<Response> getAllPendingServices(){
        return proSerService.getAllPendingServices();
    }

    @GetMapping("/search")
    public ResponseEntity<Response> searchService(@RequestParam(required = false) String name,
                                                  @RequestParam(required = false) String business_name,
                                                  @RequestParam(required = false) ProjectCategories category){
        return proSerService.searchService(name, business_name, category);
    }

    @PostMapping("/create")
    public ResponseEntity<Response> createService(@RequestBody ServiceCreationRequest requestBody){
        return proSerService.createService(requestBody);
    }

    @PatchMapping("/approve")
    public ResponseEntity<Response> setServiceApprovalStatus(@RequestParam String service_uuid, @RequestParam Boolean status){
        return proSerService.approveService(service_uuid, status);
    }
}
