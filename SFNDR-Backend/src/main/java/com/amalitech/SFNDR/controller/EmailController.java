package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.MailResponse;
import com.amalitech.SFNDR.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

    @RestController
    @RequestMapping("/api/v1/")
    /**
     * Controller for handling email sending requests.
     */
    public class EmailController {
        private final EmailService emailService;

        /**
         * Constructs the email controller with a provided email service.
         * @param emailService The service used for sending emails.
         */
        public EmailController(EmailService emailService) {
            this.emailService = emailService;
        }

        /**
         * Endpoint to send an email with optional attachments.
         *
         * @param file    Optional array of files to attach.
         * @param to      Primary recipient's email address.
         * @param cc      Optional array of CC recipients' email addresses.
         * @param subject Email subject.
         * @param body    Email body
         * @return ResponseEntity containing MailResponse indicating success or failure.
         */
        @PostMapping("mail/send")
        public ResponseEntity<MailResponse> sendMail(@RequestParam(value = "file", required = false) MultipartFile[] file, String to, String[] cc, String subject, String body) {
            return emailService.sendMail(file, to, cc, subject, body);
        }
    }
