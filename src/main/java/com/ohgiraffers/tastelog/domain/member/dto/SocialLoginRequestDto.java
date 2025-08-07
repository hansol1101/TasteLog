package com.ohgiraffers.tastelog.domain.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SocialLoginRequestDto {

    @NotBlank(message = "이메일은 필수입니다.")
    @Email(message = "올바른 이메일 형식이 아닙니다.")
    private String email;

    @NotBlank(message = "사용자명은 필수입니다.")
    private String username;

    private String profileImageUrl;

    @NotNull(message = "소셜 로그인 제공자는 필수입니다.")
    private SocialProvider provider;

    @NotBlank(message = "소셜 ID는 필수입니다.")
    private String socialId;

    public SocialLoginRequestDto(String email, String username, String profileImageUrl, 
                                SocialProvider provider, String socialId) {
        this.email = email;
        this.username = username;
        this.profileImageUrl = profileImageUrl;
        this.provider = provider;
        this.socialId = socialId;
    }

    public enum SocialProvider {
        GOOGLE, KAKAO
    }
}