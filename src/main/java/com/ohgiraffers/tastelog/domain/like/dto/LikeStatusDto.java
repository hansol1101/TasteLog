package com.ohgiraffers.tastelog.domain.like.dto;

import lombok.Getter;

@Getter
public class LikeStatusDto {

    private final boolean isLiked;
    private final Integer likesCount;

    public LikeStatusDto(boolean isLiked, Integer likesCount) {
        this.isLiked = isLiked;
        this.likesCount = likesCount;
    }
}