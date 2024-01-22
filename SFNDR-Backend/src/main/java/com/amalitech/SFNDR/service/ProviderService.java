package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.MailResponse;
import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.StatusDto;
import com.amalitech.SFNDR.payload.WorkingHourRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Service interface for Provider operations.
 */
@Service
public interface ProviderService {

    /**
     * Checks if the provider is open(available)/closed(unavailable) for new projects.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response indicating the provider's availability.
     */
    ResponseEntity<Response> isProviderAvailable(String providerUuid);

    /**
     * Sets the status of the provider open(available)/closed(unavailable).
     *
     * @param providerUuid       The UUID of the provider.
     * @param availabilityStatus DTO containing the provider's availability status.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    ResponseEntity<Response> setProviderAvailability(String providerUuid, StatusDto availabilityStatus);
    /**
     * Gets the list of appointments for a provider.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response containing the list of appointments.
     *///getting the list of projects/services for a provider
    ResponseEntity<Response> getAppointments(String providerUuid);

    /**
     * Gets provider working hours.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response containing the provider's working hours.
     */
    public ResponseEntity<Response>getWorkingHour(String providerUuid);

    /**
     * Updates the provider's working hours.
     *
     * @param providerUuid            The UUID of the provider.
     * @param workingHourRequestList  List of working hours to update.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    public ResponseEntity<Response> updateProviderWorkingHour(String providerUuid, List<WorkingHourRequest> workingHourRequestList);

    /**
     * Sets provider working hours.
     *
     * @param providerUuid            The UUID of the provider.
     * @param workingHourRequestList  List of working hours to set.
     * @return ResponseEntity with Response indicating the operation's success or failure.
     */
    public  ResponseEntity<Response>setWorkingHour(String providerUuid, List<WorkingHourRequest> workingHourRequestList);

    /**
     * Sends an email reminder to the provider with optional file attachments.
     *
     * @param providerUuid The UUID of the provider.
     * @param file         Array of files to attach (can be null or empty).
     * @param cc           Array of CC recipients' email addresses (can be null or empty).
     * @param subject      Email subject.
     * @param body         Email body text.
     * @return ResponseEntity with MailResponse indicating the operation's success or failure.
     */
    public ResponseEntity<MailResponse>sendEmailReminder(String providerUuid, MultipartFile[] file, String[] cc, String subject, String body);

}
