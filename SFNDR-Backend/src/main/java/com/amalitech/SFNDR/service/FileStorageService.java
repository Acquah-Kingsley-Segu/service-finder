package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.entity.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 *Service interface  for uploading files.
 *
 */
public interface FileStorageService {
    /**
     * Uploads an image file to the storage system.
     *
     * @param file The image file to be uploaded.
     * @return A string representing the URL or identifier of the uploaded image file.
     * @throws IOException If an error occurs during the image file upload process.
     */
    ResponseEntity<ApiResponse> uploadFile(MultipartFile file) throws IOException;
}
