package com.amalitech.SFNDR.service.impl;
import com.amalitech.SFNDR.entity.ApiResponse;
import com.amalitech.SFNDR.exception.FileHandlingException;
import com.amalitech.SFNDR.service.FileStorageService;
import com.amalitech.SFNDR.service.FileStorageService;
import com.amalitech.SFNDR.util.ImageValidation;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import org.springframework.beans.factory.annotation.Value;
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
    public ApiResponse<String> uploadFile(MultipartFile file) throws IOException {
        try {
            ImageValidation.validateImageFile(file);
            s3Client.putObject(new PutObjectRequest(bucketName, file.getOriginalFilename(), file.getInputStream(), null));
            String fileUrl = s3Client.getUrl(bucketName, file.getOriginalFilename()).toString();
            System.out.println(fileUrl);
            return new ApiResponse<>("success", fileUrl);
        } catch (FileHandlingException e) {
            return new ApiResponse<>("error", "Error uploading image: " + e.getMessage());
        } catch (AmazonServiceException e) {
            return new ApiResponse<>("error", "Error uploading image: Uploading to AWS S3 Bucket failed");
        } catch (IOException e) {
            return new ApiResponse<>("error", "Error uploading image: " + e.getMessage());
        }
    }
}
