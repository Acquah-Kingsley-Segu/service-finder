package com.amalitech.SFNDR.entity;

import com.amalitech.SFNDR.entity.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Entity class representing a user in the application.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "_user")
@ToString(exclude = "tokens")
public class User implements UserDetails {

    /**
     * The unique identifier for the user.
     */
    @Id
    @GeneratedValue
    private Integer id;


    @OneToMany(mappedBy = "user")
    private List<PasswordResetToken> tokens;
    /**
     * The universally unique identifier (UUID) for the user.
     */
    @Column(unique = true)
    private String uuid = UUID.randomUUID().toString();

    /**
     * The full name of the user.
     */
    @NotBlank(message = "Full name is mandatory")
    @Size(min = 5, message = "Enter both first name and last name")
    private String fullName;

    /**
     * The email address of the user.
     */
    @Email
    @NotBlank(message = "Email is mandatory")
    @Column(unique = true)
    private String email;

    /**
     * The password of the user.
     */
    @JsonIgnore
    private String password;

    /**
     * The phone number of the user.
     */
    @NotBlank(message = "Phone number is mandatory")
    @Column(unique = true)
    private String phoneNumber;

    /**
     * The role of the user (e.g., USER or ADMIN).
     */
    @Enumerated(EnumType.STRING)
    private Role role;

    /**
     * Indicates whether the user is enabled or disabled.
     */
    @Column( nullable = false)
    private boolean verified;

    /**
     * Indicates whether the user's account is locked.
     */
    @Column(nullable = false)
    private boolean accountLocked;

    /**
     * Timestamp indicating the creation date and time of the user account.
     */
    @Column(nullable = false)
    private LocalDateTime createdAt;

    /**
     * Timestamp indicating the date and time of the user's last login.
     */
    @Column
    private LocalDateTime lastLoginTime;

    /**
     * Represents a one-to-one relationship with the 'UserAccount' entity.
     */
    @JsonIgnore
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private UserAccount userAccount;


    /**
     * Returns the authorities (roles) granted to the user.
     *
     * @return A list of granted authorities
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    /**
     * Returns the password used to authenticate the user.
     *
     * @return The user's password
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * Returns the username used to authenticate the user.
     *
     * @return The user's email address
     */
    @Override
    public String getUsername() {
        return uuid;
    }

    /**
     * Indicates whether the user's account has expired.
     *
     * @return Always returns true (account never expires)
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Indicates whether the user's account is locked.
     * @return Always returns the value of the {@code isAccountNonLocked} field, representing
     *         whether the user account is currently locked.
     */
    @Override
    public boolean isAccountNonLocked() {
        return !accountLocked;
    }

    /**
     * Indicates whether the credentials of the user account have expired.
     * @return Always returns {@code true}
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Indicates whether the user is enabled or disabled.
     * @return Always returns the value of the {@code verified} field, representing the
     *         enabled/disabled status of the user account.
     */
    @Override
    public boolean isEnabled() {
        return verified;
    }


    /**
     * Returns the full name of the user.
     * @return A string representing the full name of the user.
     */
    public String getName() {
        return fullName;
    }


    @PrePersist
    protected void onUserCreate (){
        this.uuid = UUID.randomUUID().toString().replace("-", "_");
    }

}
