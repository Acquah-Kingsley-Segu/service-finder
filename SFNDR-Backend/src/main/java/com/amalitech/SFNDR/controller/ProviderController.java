package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.MailResponse;
import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.StatusDto;
import com.amalitech.SFNDR.payload.WorkingHourRequest;
import com.amalitech.SFNDR.service.ProviderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
/**
 * Controller class for managing providers.
 *
 * @RestController Indicates that this class is a controller and its methods return response data directly.
 * @RequestMapping Maps HTTP requests to handler methods based on the provided URI pattern.
 * @RequestMapping("/api/v1/users") Maps the controller's request handling methods to the "/api/v1/users" path.
 */
@RestController
@RequestMapping("api/v1/providers")
public class ProviderController {

    private final ProviderService providerService;

    /**
     * Constructor for the ProviderController.
     *
     * @param providerService The service responsible for provider-related operations.
     */
    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    /**
     * Retrieves the availability status of a provider.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response indicating the provider's availability.
     */
    @GetMapping("/availability/{providerUuid}")
    public ResponseEntity<Response> getProviderAvailability(@PathVariable String providerUuid) {
        return providerService.isProviderAvailable(providerUuid);
    }

    /**
     * Sets the availability status of a provider.
     *
     * @param providerUuid The UUID of the provider.
     * @param statusDto    DTO containing the provider's availability status.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    @PostMapping("/setAvailability/{providerUuid}")
    public ResponseEntity<Response> setProviderAvailability(@PathVariable String providerUuid, @RequestBody StatusDto statusDto) {
        return providerService.setProviderAvailability(providerUuid, statusDto );
    }

    /**
     * Retrieves the list of appointments for a provider.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response containing the list of appointments.
     */
    @GetMapping("/{providerUuid}/appointments")
    public ResponseEntity<Response> getProviderAppointments(@PathVariable String providerUuid) {
        return providerService.getAppointments(providerUuid);
    }

    /**
     * Retrieves the working hours of a provider.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response containing the provider's working hours.
     */
    @GetMapping("/{providerUuid}/getWorkingHour")
    public ResponseEntity<Response>getProviderWorkingHour(@PathVariable String providerUuid){
        return providerService.getWorkingHour(providerUuid);
    }


    /**
     * Sets the working hours for a provider.
     *
     * @param providerUuid            The UUID of the provider.
     * @param workingHourRequestList  List of working hours to set.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    @PostMapping("/{providerUuid}/setWorkingHour")
    public ResponseEntity<Response>setWorkingHour(@PathVariable String providerUuid, @RequestBody List<WorkingHourRequest> workingHourRequestList){
        return providerService.setWorkingHour(providerUuid,workingHourRequestList);
    }

    /**
     * Updates the working hours for a provider.
     *
     * @param providerUuid            The UUID of the provider.
     * @param workingHourRequestList  List of working hour(s) to update.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    @PutMapping("/{providerUuid}/updateWorkingHour")
    public ResponseEntity<Response> updateWorkingHour(@PathVariable String providerUuid, @RequestBody List<WorkingHourRequest> workingHourRequestList) {
        return providerService.updateProviderWorkingHour(providerUuid,workingHourRequestList);
    }

    /**
     * Sends a reminder email to the provider with optional file attachments.
     *
     * @param providerUuid The UUID of the provider.
     * @param file         Array of files to attach (can be null or empty).
     * @param to           Primary recipient's email address.
     * @param cc           Array of CC recipients' email addresses (can be null or empty).
     * @param subject      Email subject.
     * @param body         Email body text.
     * @return ResponseEntity with MailResponse indicating the operation's success or failure.
     */
    @PostMapping("/{providerUuid}/sendReminderEmail")
    public ResponseEntity<MailResponse>sendReminderEmail(@PathVariable String providerUuid, @RequestParam(value = "file", required = false) MultipartFile[] file, String to, String[] cc, String subject, String body){
        return providerService.sendEmailReminder(providerUuid, file, cc, subject, body);
    }
}
