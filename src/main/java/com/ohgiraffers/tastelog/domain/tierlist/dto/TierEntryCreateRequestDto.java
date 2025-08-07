package com.ohgiraffers.tastelog.domain.tierlist.dto;

import com.ohgiraffers.tastelog.domain.tierlist.entity.TierEntry;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TierEntryCreateRequestDto {

    @NotNull(message = "레스토랑 ID는 필수입니다.")
    private Long restaurantId;

    @NotNull(message = "티어 레벨은 필수입니다.")
    private TierEntry.TierLevel tierLevel;

    @NotNull(message = "위치는 필수입니다.")
    private Integer position;

    @Size(max = 100, message = "한줄 리뷰는 100자 이하여야 합니다.")
    private String oneLineReview;

    @Size(max = 1000, message = "상세 리뷰는 1000자 이하여야 합니다.")
    private String detailedReview;

    @Size(max = 200, message = "추천 메뉴는 200자 이하여야 합니다.")
    private String recommendedMenu;

    @Size(max = 500, message = "방문 팁은 500자 이하여야 합니다.")
    private String visitTips;

    public TierEntryCreateRequestDto(Long restaurantId, TierEntry.TierLevel tierLevel, Integer position,
                                   String oneLineReview, String detailedReview, String recommendedMenu, String visitTips) {
        this.restaurantId = restaurantId;
        this.tierLevel = tierLevel;
        this.position = position;
        this.oneLineReview = oneLineReview;
        this.detailedReview = detailedReview;
        this.recommendedMenu = recommendedMenu;
        this.visitTips = visitTips;
    }
}