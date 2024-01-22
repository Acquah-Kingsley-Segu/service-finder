package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.dto.MailResponse;
import com.amalitech.SFNDR.entity.Project;
import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.WorkingHour;
import com.amalitech.SFNDR.exception.MailServiceException;
import com.amalitech.SFNDR.service.EmailService;
import com.amalitech.SFNDR.util.GeneralSystemValidation;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.beans.factory.annotation.*;

import java.util.*;

/**
 * Implementation of the EmailService for sending emails.
 */
@Service
public class EmailServiceimpl implements EmailService {

    /**
     * Constructor for email service with system validation.
     *
     * @param generalSystemValidation Validation service dependency.
     */
    public EmailServiceimpl(GeneralSystemValidation generalSystemValidation) {
        this.generalSystemValidation = generalSystemValidation;
    }

    @Autowired
    private JavaMailSender javaMailSender;

    private GeneralSystemValidation generalSystemValidation;

    @Value("${spring.mail.username}")
    private String fromEmail;


    /**
     * Sends an email with optional file attachments.
     *
     * @param file    Array of MultipartFile objects for attachments (nullable).
     * @param to      Primary recipient email address.
     * @param cc      Array of CC recipient email addresses (nullable).
     * @param subject Subject of the email.
     * @param body    Content of the email.
     * @return ResponseEntity containing MailResponse.
     */
    @Override
    public ResponseEntity<MailResponse> sendMail(MultipartFile[] file, String to, String[] cc, String subject, String body) {
        try {
            List<String> missingFields = new ArrayList<>();

            if (ObjectUtils.isEmpty(to)) {
                missingFields.add("to");
            }

            if (ObjectUtils.isEmpty(subject)) {
                missingFields.add("subject");
            }

            if (ObjectUtils.isEmpty(body)) {
                missingFields.add("body");
            }

            if (!missingFields.isEmpty()) {
                throw new MailServiceException(missingFields);
            }

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();

            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            
            generalSystemValidation.validateEmail(to);
            if (cc != null) {
                for (String ccEmail : cc) {
                    generalSystemValidation.validateEmail(ccEmail);
                }
            }

            mimeMessageHelper.setFrom(fromEmail);
            mimeMessageHelper.setTo(to);
            mimeMessageHelper.setCc(cc);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(body);

            if (file != null) {
                for (int i = 0; i < file.length; i++) {
                    mimeMessageHelper.addAttachment(
                            file[i].getOriginalFilename(),
                            new ByteArrayResource(file[i].getBytes()));
                }
            }
            javaMailSender.send(mimeMessage);

            return ResponseEntity.status(HttpStatus.OK).body(new MailResponse("Mail sent successfully", 200, "OK", "/mail/send"));

        } catch (MailServiceException e) {
            // Rethrow custom exception
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MailResponse(e.getMessage(), e.getStatus(), e.getError(), e.getPath()));

        }
        catch (IllegalArgumentException ex){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new MailResponse(ex.getMessage(), 400, "BAD REQUEST", "/mail/send"));
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    public String composeEmailBody( ) {
        return "Hello \n\n"
                + "This is a reminder for your upcoming project:\n\n"
                + "Project Name: Service Finder Provider" + "\n"
                + "Project Category: Software Engineering "  + "\n"
                + "Client On Project: Amalitech " + "\n"
                + "Please try your best to meet the deadlines." + "\n"
                + "Thank you!";
    }


}
