package com.amalitech.SFNDR.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class UserAccountDTO {
    private String uuid;
    private UserResponse user;
    private Boolean isPro;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginTime;
}
