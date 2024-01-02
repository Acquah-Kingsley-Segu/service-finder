package com.amalitech.SFNDR.service;

import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProjectStatus;
import com.amalitech.SFNDR.payload.ProjectCreateRequest;
import com.amalitech.SFNDR.payload.ResourceRequest;
import org.springframework.http.ResponseEntity;

/**
 * Service class for handling project related operations.
 */
public interface ProjectService {

    /**
     * get all projects on the system
     * @return a list of all projects
     */
    ResponseEntity<AuthenticationResponse<Object>> getAllProjects();

    /**
     * searches projects based on filters provided
     * @param authenticatedUser user(client/provider) performing action
     * @param user_uuid uuid of other user(client/provider) associated to project
     * @param status project status
     * @param category project category
     * @param archiveStatus archiving status of project
     * @return list of project(s)
     */
    ResponseEntity<AuthenticationResponse<Object>> searchProjects(ResourceRequest authenticatedUser,
                                                                  String user_uuid,
                                                                  ProjectStatus status,
                                                                  ProjectCategories category,
                                                                  Boolean archiveStatus);

    /**
     * creates a new project
     * @param project details of project to be created
     * @return new project created
     */
    ResponseEntity<AuthenticationResponse<Object>> createProject(ProjectCreateRequest project);

    /**
     * updates the status of a project
     * @param uuid id of the project
     * @param status status to set project to
     * @return an updated status project
     */
    ResponseEntity<AuthenticationResponse<Object>> updateProjectStatus(String uuid, ProjectStatus status);

    /**
     * archives an IN_PROGRESS project
     * @param projectUuid id of project to archive
     * @param archiveStatus status to set project archive to
     * @return updated archive status
     */
    ResponseEntity<AuthenticationResponse<Object>> archiveProject(String projectUuid, Boolean archiveStatus);
}
