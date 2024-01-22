package com.amalitech.SFNDR.payload;

import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.File;

/**
 * Payload data a provider sends when
 * they are creating a service
 */
@Data
@Builder
@AllArgsConstructor
public class ServiceCreationRequest {
    private ProjectCategories category;
    private Integer experience;
    private File certificateImage;
    private File pastProject;
}
