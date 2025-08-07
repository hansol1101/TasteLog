package com.ohgiraffers.tastelog.domain.tierlist.dto;

import com.ohgiraffers.tastelog.domain.member.dto.UserResponseDto;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class TierListResponseDto {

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

    public TierListResponseDto(TierList tierList) {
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
    }
}