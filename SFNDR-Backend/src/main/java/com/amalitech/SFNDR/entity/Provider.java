package com.amalitech.SFNDR.entity;

import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

/**
 * A database entity representing a provider profile
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Provider {

    @Id
    @GeneratedValue
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false)
    private Boolean availabilityStatus;

    @OneToOne(mappedBy = "provider")
    @ToString.Exclude
    private UserAccount account;

    @Column(nullable = false)
    @Enumerated(value = EnumType.STRING)
    private ProviderStatus status;

    @OneToMany(mappedBy = "provider")
    @ToString.Exclude
    private List<ProviderService> services;

    @OneToMany(mappedBy = "provider")
    @ToString.Exclude
    private List<WorkingHour> workingHours;

    @PrePersist
    protected void onProviderCreate(){
        this.availabilityStatus = false;
        this.uuid = UUID.randomUUID().toString().replace("-", "_");
    }
}
