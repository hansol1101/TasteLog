package com.ohgiraffers.tastelog.domain.tierlist.dto;

import com.ohgiraffers.tastelog.domain.restaurant.dto.RestaurantDto;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierEntry;
import lombok.Getter;

@Getter
public class TierEntryDto {

    private final Long id;
    private final RestaurantDto restaurant;
    private final String tierLevel;
    private final Integer position;
    private final String oneLineReview;
    private final String detailedReview;
    private final String recommendedMenu;
    private final String visitTips;
    private final Boolean hasPhoto;

    public TierEntryDto(TierEntry tierEntry) {
        this.id = tierEntry.getId();
        this.restaurant = new RestaurantDto(tierEntry.getRestaurant());
        this.tierLevel = tierEntry.getTierLevel().name();
        this.position = tierEntry.getPosition();
        this.oneLineReview = tierEntry.getOneLineReview();
        this.detailedReview = tierEntry.getDetailedReview();
        this.recommendedMenu = tierEntry.getRecommendedMenu();
        this.visitTips = tierEntry.getVisitTips();
        this.hasPhoto = tierEntry.getHasPhoto();
    }
}