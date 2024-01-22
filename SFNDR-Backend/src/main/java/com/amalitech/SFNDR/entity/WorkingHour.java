package com.amalitech.SFNDR.entity;

import com.amalitech.SFNDR.entity.enums.Days;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

/**
 * Database model representing a provider's configured working hours
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class WorkingHour {
    @Id
    @GeneratedValue
    private Integer id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Days day;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @ManyToOne(targetEntity = Provider.class, fetch = FetchType.LAZY)
    @JoinColumn(referencedColumnName = "id")
    @JsonIgnore
    private Provider provider;
}
