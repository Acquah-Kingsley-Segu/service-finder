package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.config.JwtService;
import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.amalitech.SFNDR.dto.StatusResponse;
import com.amalitech.SFNDR.entity.Project;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProjectStatus;
import com.amalitech.SFNDR.payload.ProjectCreateRequest;
import com.amalitech.SFNDR.payload.ResourceRequest;
import com.amalitech.SFNDR.repository.ProjectRepository;
import com.amalitech.SFNDR.repository.UserRepository;
import com.amalitech.SFNDR.service.ProjectService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service class for handling project related operations.
 */
@Service
@RequiredArgsConstructor
public class ProjectServiceImp implements ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    /**
     * get all projects on the system
     * @return a list of all projects
     */
    @Override
    public ResponseEntity<AuthenticationResponse<Object>> getAllProjects() {
        List<Project> projects = projectRepository.findAll();

        var status = StatusResponse
                .builder()
                .code(200)
                .message(projects.size() + " project(s) queried.")
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(
                AuthenticationResponse
                        .builder()
                        .status(status)
                        .data(projects)
                        .build()
        );
    }

    /**
     * searches projects based on filters provided
     * @param authenticatedUser user(client/provider) performing action
     * @param user_uuid uuid of other user(client/provider) associated to project
     * @param status project status
     * @param category project category
     * @param archiveStatus archiving status of project
     * @return list of project(s)
     */
    @Override
    public ResponseEntity<AuthenticationResponse<Object>> searchProjects(ResourceRequest authenticatedUser,
                                                                         String user_uuid,
                                                                         ProjectStatus status,
                                                                         ProjectCategories category,
                                                                         Boolean archiveStatus) {

        /* Todo 2: check which user is logged in and whether they are clients or providers */

        var authenticatedUserUuid = jwtService.extractUsername(authenticatedUser.getUserJWT());
        var client = userRepository.findByUuid(authenticatedUserUuid);
        User provider = userRepository.findByUuid(user_uuid);

        if (user_uuid != null && provider == null)
            throw new EntityNotFoundException("Provider with id(" + user_uuid + ") is not found.");

        List<Project> projects = projectRepository.findByFilters(client, provider, status, category, archiveStatus);

        var httpStatus = StatusResponse
                .builder()
                .code(200)
                .message(projects.size() + " project(s) queried.")
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(
                AuthenticationResponse
                        .builder()
                        .status(httpStatus)
                        .data(projects)
                        .build()
        );
    }

    /**
     * creates a new project
     * @param project details of project to be created
     * @return new project created
     */
    @Override
    public ResponseEntity<AuthenticationResponse<Object>> createProject(ProjectCreateRequest project) {
        User client = userRepository.findById(project.getClient()).orElseThrow(() -> new EntityNotFoundException("Client does not exist"));
        User provider = userRepository.findById(project.getProvider()).orElseThrow(() -> new EntityNotFoundException("Provider does not exist"));

        Project createdProject = projectRepository.save(Project
                .builder()
                .name(project.getName())
                .description(project.getDescription())
                .category(project.getCategory())
                .client(client)
                .provider(provider)
                .build());

        var status = StatusResponse
                .builder()
                .code(201)
                .message("Project was created successfully.")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(AuthenticationResponse
                .builder()
                .status(status)
                .data(createdProject)
                .build());
    }

    /**
     * updates the status of a project
     * @param uuid id of the project
     * @param status status to set project to
     * @return an updated status project
     */
    @Override
    public ResponseEntity<AuthenticationResponse<Object>> updateProjectStatus(String uuid, ProjectStatus status) {
        /* Todo 1: check if user is authenticated and authorized to make change */


        Project project = projectRepository.findByUuid(uuid);
        if (project == null)
            throw new EntityNotFoundException("Project with id(" + uuid + ") is not found.");

        /* Todo 2: confirm with CLIENT if the status update request was made by PROVIDER  */
        if (project.getStatus() == ProjectStatus.TODO && status == ProjectStatus.IN_PROGRESS){
            project.setStatus(status);
        }else if (project.getStatus() == ProjectStatus.IN_PROGRESS && status == ProjectStatus.DONE){
            project.setStatus(status);
        }else {
            throw new IllegalArgumentException("Project to be updated has a status(" + project.getStatus().name() + ") higher than status(" + status.name() + ") provided");
        }
        projectRepository.save(project);

        var httpStatus = StatusResponse
                .builder()
                .code(201)
                .message("Project was created successfully.")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(AuthenticationResponse
                .builder()
                .status(httpStatus)
                .data(project)
                .build());
    }

    /**
     * archives an IN_PROGRESS project
     * @param projectUuid id of project to archive
     * @param archiveStatus status to set project archive to
     * @return updated archive status
     */
    @Override
    public ResponseEntity<AuthenticationResponse<Object>> archiveProject(String projectUuid, Boolean archiveStatus) {
        var project = projectRepository.findByUuid(projectUuid);

        if (project == null)
            throw new EntityNotFoundException("Project with id(" + projectUuid + ") is not found.");

        if (project.getStatus() == ProjectStatus.IN_PROGRESS){
            project.setClientArchived(archiveStatus);
            projectRepository.save(project);
        }else {
            throw new IllegalArgumentException("Project with status(" + project.getStatus() + ") can't be archived");
        }


        var httpStatus = StatusResponse
                .builder()
                .code(201)
                .message("Project archive status was updated successfully.")
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(AuthenticationResponse
                .builder()
                .status(httpStatus)
                .data(project)
                .build());
    }
}
