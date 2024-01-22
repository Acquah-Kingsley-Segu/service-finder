package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.dto.*;
import com.amalitech.SFNDR.entity.Project;
import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.WorkingHour;
import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import com.amalitech.SFNDR.exception.WorkingHourNotFoundException;
import com.amalitech.SFNDR.payload.WorkingHourRequest;
import com.amalitech.SFNDR.repository.ProviderRepository;
import com.amalitech.SFNDR.repository.WorkingHourRepository;
import com.amalitech.SFNDR.service.EmailService;
import com.amalitech.SFNDR.service.ProjectService;
import com.amalitech.SFNDR.service.ProviderService;
import com.amalitech.SFNDR.service.WorkingHourService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProviderServiceImpl implements ProviderService {
private final ProviderRepository providerRepository;
private final ProjectService projectService;
private final WorkingHourService workingHourService;

private final EmailService emailService;

private final WorkingHourRepository workingHourRepository;

    public ProviderServiceImpl(ProviderRepository providerRepository, ProjectService projectService, WorkingHourService workingHourService, EmailService emailService,  WorkingHourRepository workingHourRepository) {
        this.providerRepository = providerRepository;
        this.projectService = projectService;
        this.workingHourService = workingHourService;
        this.emailService = emailService;
        this.workingHourRepository = workingHourRepository;
    }

    /**
     * Checks if the provider is available for work based on the specified UUID.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response indicating whether the provider is available.
     * @throws RuntimeException If the provider with the given UUID is not found.
     */
    @Override
    public ResponseEntity<Response> isProviderAvailable(String providerUuid) {
        Provider provider = providerRepository.findByUuid(providerUuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        SuccessResponse responseBody=new SuccessResponse(HttpStatus.OK.value(),"Provider is available for work");

        return ResponseEntity.status(HttpStatus.OK).body(responseBody.buildResponseBody(provider.getAvailabilityStatus()));
    }

    /**
     * Sets the availability status of the provider based on the specified UUID.
     *
     * @param providerUuid      The UUID of the provider.
     * @param availabilityStatus DTO containing the new availability status.
     * @return ResponseEntity with Response indicating the success of the operation.
     * @throws RuntimeException If the provider with the given UUID is not found.
     */
    @Override
    public ResponseEntity<Response> setProviderAvailability(String providerUuid, StatusDto availabilityStatus) {
        Provider provider = providerRepository.findByUuid(providerUuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        provider.setAvailabilityStatus(availabilityStatus.isStatus());
        providerRepository.save(provider);

        SuccessResponse responseBody=new SuccessResponse(HttpStatus.OK.value(),"Provider is availability changed");

        return ResponseEntity.status(HttpStatus.OK).body(responseBody.buildResponseBody(provider.getAvailabilityStatus()));
    }


    // TODO 1:Implement appointment service. Once the service is created, provider can
    //  get appointment deatials.
    /**
     * Retrieves the list of appointments for the provider based on the specified UUID.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response containing the list of appointments.
     * @throws RuntimeException If the provider with the given UUID is not found.
     */
    @Override
    public ResponseEntity<Response> getAppointments(String providerUuid) {

        Provider provider = providerRepository.findByUuid(providerUuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        return null;

    }

    /**
     * Retrieves the working hours for the provider based on the specified UUID.
     *
     * @param providerUuid The UUID of the provider.
     * @return ResponseEntity with Response indicating the success of the operation and the working hours.
     * @throws RuntimeException If the provider with the given UUID is not found.
     */
    @Override
    public ResponseEntity<Response> getWorkingHour(String providerUuid) {
        try {
            Provider provider = providerRepository.findByUuid(providerUuid)
                    .orElseThrow(() -> new RuntimeException("Provider not found for UUID: " + providerUuid));

            List<WorkingHour> workingHours = provider.getWorkingHours();
            if (workingHours.isEmpty()) {
                ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), "No working hours found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse.displayError());
            }
            SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), "Working hours obtained successfully");
            return ResponseEntity.status(HttpStatus.OK).body(responseBody.buildResponseBody(provider.getWorkingHours()));
        } catch (RuntimeException e) {
            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse.displayError());
        }
    }

    /**
     * Updates the working hours for the provider based on the specified UUID and working hour requests.
     *
     * @param providerUuid           The UUID of the provider.
     * @param workingHourRequestList List of working hour requests containing updated details.
     * @return ResponseEntity with Response indicating the success of the operation and the updated working hours.
     * @throws WorkingHourNotFoundException If a working hour with the specified day is not found.
     * @throws RuntimeException           If the provider with the given UUID is not found or for other internal errors.
     */
    @Override
    public ResponseEntity<Response> updateProviderWorkingHour(String providerUuid, List<WorkingHourRequest> workingHourRequestList) {
        try {
            Provider provider = providerRepository.findByUuid(providerUuid)
                    .orElseThrow(() -> new RuntimeException("Provider not found"));

            List<WorkingHour> updatedWorkingHours = new ArrayList<>();
            // TODO 1:Implement account Status check. Once the account is approved, provider can
            //  set working hours.
            for (WorkingHourRequest workingHourRequest : workingHourRequestList) {
                WorkingHour existingWorkingHour = workingHourRepository.findByDay(workingHourRequest.getDay())
                        .orElseThrow(() -> new RuntimeException("WorkingHour not found with Day " + workingHourRequest.getDay().name()));

                existingWorkingHour.setStartTime(workingHourRequest.getStartTime());
                existingWorkingHour.setEndTime(workingHourRequest.getEndTime());
                workingHourRepository.save(existingWorkingHour);
                updatedWorkingHours.add(existingWorkingHour);
            }
            provider.setWorkingHours(updatedWorkingHours);
            providerRepository.save(provider);

            SuccessResponse responseBody = new SuccessResponse(HttpStatus.OK.value(), "Working hours updated successfully");
            return ResponseEntity.status(HttpStatus.OK).body(responseBody.buildResponseBody(provider.getWorkingHours()));

        } catch (WorkingHourNotFoundException e) {
            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse.displayError());
        } catch (Exception e) {
            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse.displayError());
        }
    }


    /**
     * Sets the working hours for the provider based on the specified UUID and working hour requests.
     *
     * @param providerUuid           The UUID of the provider.
     * @param workingHourRequestList List of working hour requests containing details to set.
     * @return ResponseEntity with Response indicating the success of the operation and the set working hours.
     * @throws RuntimeException     If the provider with the given UUID is not found or for other internal errors.
     */
    @Override
    public ResponseEntity<Response> setWorkingHour(String providerUuid, List<WorkingHourRequest> workingHourRequestList) {
        Provider provider = providerRepository.findByUuid(providerUuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        List<WorkingHour> workingHours=new ArrayList<>();
        if (workingHours.size() > 7) {
            ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Exceeded maximum allowed working hours (7 days)");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse.displayError());
        }

        for (WorkingHourRequest workingHourRequest : workingHourRequestList) {
            WorkingHour newWorkingHour = new WorkingHour();

            newWorkingHour.setDay(workingHourRequest.getDay());
            newWorkingHour.setStartTime(workingHourRequest.getStartTime());
            newWorkingHour.setEndTime(workingHourRequest.getEndTime());
            newWorkingHour.setProvider(provider);

            workingHourRepository.save(newWorkingHour);
            workingHours.add(newWorkingHour);
        }
        SuccessResponse responseBody=new SuccessResponse(HttpStatus.OK.value(),"Working hour set");
        return ResponseEntity.status(HttpStatus.OK).body(responseBody.buildResponseBody(provider.getWorkingHours()));
    }

    // TODO 2: Implement appointment service. Once the service is created, update the email body accordingly.

    /**
     * Sends an email reminder to the provider with optional file attachments.
     *
     * @param providerUuid The UUID of the provider.
     * @param file         Array of files to attach (can be null or empty).
     * @param cc           Array of CC recipients' email addresses (can be null or empty).
     * @param subject      Email subject.
     * @param body         Email body text.
     * @return ResponseEntity with MailResponse indicating the operation's success or failure.
     * @throws RuntimeException If the provider with the given UUID is not found.
     */
    @Override
    public ResponseEntity<MailResponse> sendEmailReminder(String providerUuid, MultipartFile[] file,  String[] cc, String subject, String body) {

        try { Provider provider = providerRepository.findByUuid(providerUuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

            String emailBody = emailService.composeEmailBody();

            String emailRecipient=provider.getAccount().getUser().getEmail();

            return emailService.sendMail(file, emailRecipient, cc, subject, emailBody);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new MailResponse(e.getMessage(), HttpStatus.NOT_FOUND.value(), "NOT FOUND", "/mail/sendReminder"));
        }
    }
}
