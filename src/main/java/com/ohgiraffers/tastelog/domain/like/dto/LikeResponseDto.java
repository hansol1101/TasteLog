package com.ohgiraffers.tastelog.domain.like.dto;

import lombok.Getter;

@Getter
public class LikeResponseDto {

    private final boolean isLiked;
    private final Integer likesCount;
    private final String message;

    public LikeResponseDto(boolean isLiked, Integer likesCount, String message) {
        this.isLiked = isLiked;
        this.likesCount = likesCount;
        this.message = message;
    }

    public static LikeResponseDto liked(Integer likesCount) {
        return new LikeResponseDto(true, likesCount, "좋아요를 추가했습니다.");
    }

    public static LikeResponseDto unliked(Integer likesCount) {
        return new LikeResponseDto(false, likesCount, "좋아요를 취소했습니다.");
    }
}