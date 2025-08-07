package com.ohgiraffers.tastelog.domain.tierlist.dto;

import com.ohgiraffers.tastelog.domain.member.dto.UserResponseDto;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class TierListWithLikeDto {

    private final Long id;
    private final UserResponseDto user;
    private final String title;
    private final String description;
    private final String theme;
    private final String status;
    private final Integer likesCount;
    private final Integer viewCount;
    private final Integer commentCount;
    private final Integer shareCount;
    private final String uniqueUrl;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final LocalDateTime publishedAt;
    private final List<TierEntryDto> tierEntries;
    private final Boolean isLikedByMe;

    public TierListWithLikeDto(TierList tierList, Boolean isLikedByMe) {
        this.id = tierList.getId();
        this.user = new UserResponseDto(tierList.getUser());
        this.title = tierList.getTitle();
        this.description = tierList.getDescription();
        this.theme = tierList.getTheme();
        this.status = tierList.getStatus().name();
        this.likesCount = tierList.getLikesCount();
        this.viewCount = tierList.getViewCount();
        this.commentCount = tierList.getCommentCount();
        this.shareCount = tierList.getShareCount();
        this.uniqueUrl = tierList.getUniqueUrl();
        this.createdAt = tierList.getCreatedAt();
        this.updatedAt = tierList.getUpdatedAt();
        this.publishedAt = tierList.getPublishedAt();
        this.tierEntries = tierList.getTierEntries().stream()
                .map(TierEntryDto::new)
                .collect(Collectors.toList());
        this.isLikedByMe = isLikedByMe;
    }

    // 기본 TierListResponseDto에서 변환
    public TierListWithLikeDto(TierListResponseDto tierListDto, Boolean isLikedByMe) {
        this.id = tierListDto.getId();
        this.user = tierListDto.getUser();
        this.title = tierListDto.getTitle();
        this.description = tierListDto.getDescription();
        this.theme = tierListDto.getTheme();
        this.status = tierListDto.getStatus();
        this.likesCount = tierListDto.getLikesCount();
        this.viewCount = tierListDto.getViewCount();
        this.commentCount = tierListDto.getCommentCount();
        this.shareCount = tierListDto.getShareCount();
        this.uniqueUrl = tierListDto.getUniqueUrl();
        this.createdAt = tierListDto.getCreatedAt();
        this.updatedAt = tierListDto.getUpdatedAt();
        this.publishedAt = tierListDto.getPublishedAt();
        this.tierEntries = tierListDto.getTierEntries();
        this.isLikedByMe = isLikedByMe;
    }
}