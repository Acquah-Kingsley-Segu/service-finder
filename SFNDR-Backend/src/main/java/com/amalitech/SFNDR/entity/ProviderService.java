package com.amalitech.SFNDR.entity;

import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Service rendered by providers database table
 */
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProviderService {

    @Id
    @GeneratedValue
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String serviceCertificate;

    @Column(nullable = false)
    private Integer experience;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ProjectCategories category;

    @Column
    private Double startCost;

    @Column(nullable = false)
    private boolean approvedStatus;

    @Column(nullable = false)
    private String image;

    @ManyToOne(targetEntity = Provider.class)
    @JoinColumn(name = "provider_id", referencedColumnName = "id")
    @JsonIgnore
    private Provider provider;

    @PrePersist
    protected void onServiceCreate(){
        this.uuid = UUID.randomUUID().toString().replace("-", "_");
        this.approvedStatus = false;
    }
}
