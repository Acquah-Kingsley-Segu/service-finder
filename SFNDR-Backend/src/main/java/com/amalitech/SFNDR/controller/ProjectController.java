package com.amalitech.SFNDR.controller;

import com.amalitech.SFNDR.dto.AuthenticationResponse;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProjectStatus;
import com.amalitech.SFNDR.payload.ProjectCreateRequest;
import com.amalitech.SFNDR.payload.ResourceRequest;
import com.amalitech.SFNDR.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller class for project related actions
 */
@RestController
@RequestMapping("api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService service;

    /**
     * Handles the all project retrieval service
     * @return List of all application projects
     */
    @GetMapping("/admin")
    public ResponseEntity<AuthenticationResponse<Object>> getAllProjects(){
        return service.getAllProjects();
    }

    /**
     * Handles project search based on filters
     *
     * @param user_uuid uuid of other user(client/provider) associated to project
     * @param status project status
     * @param category project category
     * @param archiveStatus archiving status of project
     * @return list of project(s)
     */
    @GetMapping("/search")
    public ResponseEntity<AuthenticationResponse<Object>> searchProjects(@RequestBody ResourceRequest authCredentials,
                                                        @RequestParam(name = "user_id", required = false) String user_uuid,
                                                        @RequestParam(required = false) ProjectStatus status,
                                                        @RequestParam(required = false) ProjectCategories category,
                                                        @RequestParam(required = false) Boolean archiveStatus){
        return service.searchProjects(authCredentials, user_uuid, status, category, archiveStatus);
    }


    /**
     * Handles project creation service
     * @param project details of project to be created
     * @return new project created
     */
    @PostMapping("/create")
    public ResponseEntity<AuthenticationResponse<Object>> createProject(@RequestBody ProjectCreateRequest project){
        return service.createProject(project);
    }

    /**
     * Handles project status updating service
     * @param uuid id of the project
     * @param status status to set project to
     * @return an updated status project
     */
    @PutMapping("/update/status")
    public ResponseEntity<AuthenticationResponse<Object>> updateProjectStatus(@RequestParam String uuid, @RequestParam ProjectStatus status){
        return service.updateProjectStatus(uuid, status);
    }

    /**
     * Handles an IN_PROGRESS project archiving service
     * @param uuid id of project to archive
     * @param archiveStatus status to set project archive to
     * @return updated archive status
     */
    @PutMapping("/archive")
    public  ResponseEntity<AuthenticationResponse<Object>> archiveProject(@RequestParam String uuid,
                                                                          @RequestParam Boolean archiveStatus){
        return service.archiveProject(uuid, archiveStatus);
    }
}
