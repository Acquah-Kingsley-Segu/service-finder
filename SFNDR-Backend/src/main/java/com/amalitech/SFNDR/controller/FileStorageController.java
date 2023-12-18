package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.entity.ApiResponse;
import com.amalitech.SFNDR.service.FileStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


/**
 * Controller class for handling file storage operations
 */
@RequestMapping("/api/v1")
@RestController
public class FileStorageController {

    private final FileStorageService StorageService;

    public FileStorageController(FileStorageService storageService) {
        StorageService = storageService;
    }

    /**
     * Endpoint for uploading images.
     *
     * @param file The image file to be uploaded.
     * @return ResponseEntity containing the result of the upload operation.
     * @throws Exception If an error occurs during the upload process.
     */
    @PostMapping("/UploadImage")
    public ResponseEntity<ApiResponse<String>>
    UploadFile(@RequestBody MultipartFile file) throws Exception {

        return ResponseEntity.ok(StorageService.uploadFile(file));

    }
}
