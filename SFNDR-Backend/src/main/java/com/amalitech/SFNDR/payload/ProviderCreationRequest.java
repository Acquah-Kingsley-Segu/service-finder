package com.amalitech.SFNDR.payload;

import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import org.springframework.web.multipart.MultipartFile;

/**
 * Payload representation of data a user sends
 * when they want to create a provider profile
 */
@Data
@Builder
@AllArgsConstructor
public class ProviderCreationRequest {
    private String businessName;
    private ProjectCategories category;
    private Integer experience;
    private MultipartFile certificateImage;
    private MultipartFile pastProject;
    private Double startCost;
}
