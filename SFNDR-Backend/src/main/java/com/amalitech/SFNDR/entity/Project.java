package com.amalitech.SFNDR.entity;

import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProjectStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entity class representing a project in the application.
 */
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    @Id
    @GeneratedValue
    private Integer id;

    @Column(unique = true,nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectCategories category;

    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "client_id", referencedColumnName = "id")
    private User client;

    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "provider_id", referencedColumnName = "id")
    private User provider;

    @Column(nullable = false)
    private boolean  isClientArchived;

    @Column(nullable = false)
    private  boolean isProviderArchived;

    @PrePersist
    protected void onEntityCreate(){
        if (status == null)
            status = ProjectStatus.TODO;
        uuid = UUID.randomUUID().toString();
        isClientArchived = false;
        isProviderArchived = false;
    }
}
