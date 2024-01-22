package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.Project;
import com.amalitech.SFNDR.entity.User;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for accessing and managing User entities in the database
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {

    /**
     * query projects based on client
     * @param client client who created project
     * @return List of client projects
     */
    List<Project> findByClient(User client);

    /**
     * query project based on project uuid
     * @param uuid project uuid
     * @return a project
     */
    Project findByUuid(String uuid);

    /**
     * queries projects based on filters
     * @param client user(client/provider) performing action
     * @param provider uuid of other user(client/provider) associated to project
     * @param status project status
     * @param category project category
     * @param archiveStatus archiving status of project
     * @return list of project(s)
     */
    @Query("SELECT project FROM Project project WHERE "+
            "(:client is null OR project.client = :client) AND "+
            "(:provider is null OR project.provider = :provider) AND "+
            "(:status is null OR project.status = :status) AND "+
            "(:category is null OR project.category = :category) AND "+
            "(:archiveStatus is null OR project.isClientArchived = :archiveStatus)")
    List<Project> findByFilters(@Param("client") User client,
                                @Param("provider") User provider,
                                @Param("status") ProjectStatus status,
                                @Param("category") ProjectCategories category,
                                @Param("archiveStatus") Boolean archiveStatus);

    List<Project> findByProviderId(int providerId);
}
