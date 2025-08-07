package com.ohgiraffers.tastelog.domain.member.dto;

import lombok.Getter;

@Getter
public class LoginResponseDto {

    private final String accessToken;
    private final String tokenType;
    private final UserResponseDto user;

    public LoginResponseDto(String accessToken, UserResponseDto user) {
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
        this.user = user;
    }
}