package com.amalitech.SFNDR.payload;

import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * Payload class representing a registration request.
 */
@Data
@Builder
@AllArgsConstructor
public class ProjectCreateRequest {
    private String name;
    private String description;
    private ProjectCategories category;
    private Integer client;
    @Null
    private Integer provider;
}
