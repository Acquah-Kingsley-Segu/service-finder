package com.amalitech.SFNDR.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.util.UUID;

/**
 * Entity class representing user account information.
 * This class is mapped to the "user_account" table in the database and includes fields
 * such as user ID, user reference, provider status, and ID verification status.
 */

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user_account")
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String uuid;

    @OneToOne(targetEntity = User.class)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ToString.Exclude
    private User user;

    @OneToOne(targetEntity = Provider.class)
    @JoinColumn(name = "provider_details", referencedColumnName = "id")
    @JsonIgnore
    private Provider provider;

    @Column(nullable = false)
    private boolean isProvider;

    @Column(nullable = false)
    private Boolean IDVerified;

    public void setIsProvider(boolean isProvider){
        this.isProvider = isProvider;
    }

    @PrePersist
    protected void OnAccountCreate(){
        this.uuid = UUID.randomUUID().toString().replace("-", "_");
    }
}
