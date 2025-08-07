package com.ohgiraffers.tastelog.domain.member.dto;

import com.ohgiraffers.tastelog.domain.member.entity.User;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UserResponseDto {

    private final Long id;
    private final String email;
    private final String username;
    private final String profileImageUrl;
    private final String bio;
    private final LocalDateTime createdAt;
    private final Boolean isActive;

    public UserResponseDto(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.username = user.getUsername();
        this.profileImageUrl = user.getProfileImageUrl();
        this.bio = user.getBio();
        this.createdAt = user.getCreatedAt();
        this.isActive = user.getIsActive();
    }
}