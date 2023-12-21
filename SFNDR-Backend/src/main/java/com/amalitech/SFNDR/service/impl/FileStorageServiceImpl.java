package com.amalitech.SFNDR.service.impl;
import com.amalitech.SFNDR.entity.ApiResponse;
import com.amalitech.SFNDR.exception.FileHandlingException;
import com.amalitech.SFNDR.service.FileStorageService;
import com.amalitech.SFNDR.util.ImageValidation;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Implementation class for FileStorageService handling image uploads to AWS S3.
 */
@Service
public class FileStorageServiceImpl implements FileStorageService {
    @Value("${cloud.aws.s3.bucket-name}")
    private String bucketName;

    @Value("${cloud.storage.base-url}")
    private String baseUrl;

    private AmazonS3 s3Client;


    public FileStorageServiceImpl(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }


    /**
     * Uploads an image file to AWS S3 bucket after validating it.
     *
     * @param file The image file to upload.
     * @return The URL of the uploaded image.
     * @throws IOException If an error occurs during the file upload.
     */
    public ResponseEntity<ApiResponse> uploadFile(MultipartFile file) throws IOException {
        try {

            if (ImageValidation.validateImageFile(file)) {

                s3Client.putObject(new PutObjectRequest(bucketName, file.getOriginalFilename(), file.getInputStream(), null));
                String fileUrl = s3Client.getUrl(bucketName, file.getOriginalFilename()).toString();

                return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(200, fileUrl, "success"));

            }else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(400,null, "Valid Image is required"));

            }

        } catch (FileHandlingException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getStatus(),e.getMessage(),null));
            }
        catch (AmazonServiceException e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getStatusCode(),e.getMessage(),e.getErrorCode()));
        }

    }
}
