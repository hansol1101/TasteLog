package com.ohgiraffers.tastelog.domain.auth.service;

import com.ohgiraffers.tastelog.domain.member.dto.*;
import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.member.repository.UserRepository;
import com.ohgiraffers.tastelog.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public UserResponseDto signUp(SignUpRequestDto requestDto) {
        validateSignUpRequest(requestDto);

        String encodedPassword = passwordEncoder.encode(requestDto.getPassword());

        User user = User.builder()
                .email(requestDto.getEmail())
                .username(requestDto.getUsername())
                .password(encodedPassword)
                .profileImageUrl(requestDto.getProfileImageUrl())
                .bio(requestDto.getBio())
                .build();

        User savedUser = userRepository.save(user);
        return new UserResponseDto(savedUser);
    }

    public LoginResponseDto login(LoginRequestDto requestDto) {
        User user = userRepository.findActiveUserByEmail(requestDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        if (!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        if (!user.getIsActive()) {
            throw new IllegalArgumentException("비활성화된 계정입니다.");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getId());
        UserResponseDto userResponse = new UserResponseDto(user);

        return new LoginResponseDto(token, userResponse);
    }

    @Transactional
    public LoginResponseDto socialLogin(SocialLoginRequestDto requestDto) {
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseGet(() -> createSocialUser(requestDto));

        if (!user.getIsActive()) {
            throw new IllegalArgumentException("비활성화된 계정입니다.");
        }

        updateSocialUserInfo(user, requestDto);

        String token = jwtUtil.generateToken(user.getEmail(), user.getId());
        UserResponseDto userResponse = new UserResponseDto(user);

        return new LoginResponseDto(token, userResponse);
    }

    private User createSocialUser(SocialLoginRequestDto requestDto) {
        String uniqueUsername = generateUniqueUsername(requestDto.getUsername());

        User user = User.builder()
                .email(requestDto.getEmail())
                .username(uniqueUsername)
                .profileImageUrl(requestDto.getProfileImageUrl())
                .socialProvider(User.SocialProvider.valueOf(requestDto.getProvider().name()))
                .socialId(requestDto.getSocialId())
                .build();

        return userRepository.save(user);
    }

    private void updateSocialUserInfo(User user, SocialLoginRequestDto requestDto) {
        if (requestDto.getProfileImageUrl() != null && 
            !requestDto.getProfileImageUrl().equals(user.getProfileImageUrl())) {
            user.updateProfile(requestDto.getProfileImageUrl(), user.getBio());
        }
    }

    private String generateUniqueUsername(String baseUsername) {
        String username = baseUsername;
        int counter = 1;

        while (userRepository.existsByUsername(username)) {
            username = baseUsername + counter;
            counter++;
        }

        return username;
    }

    private void validateSignUpRequest(SignUpRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException("이미 사용중인 이메일입니다.");
        }

        if (userRepository.existsByUsername(requestDto.getUsername())) {
            throw new IllegalArgumentException("이미 사용중인 사용자명입니다.");
        }
    }

}