package com.ohgiraffers.tastelog.domain.restaurant.dto;

import com.ohgiraffers.tastelog.domain.restaurant.entity.Restaurant;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class RestaurantDto {

    private final Long id;
    private final String name;
    private final String address;
    private final String roadAddress;
    private final String phone;
    private final String category;
    private final BigDecimal latitude;
    private final BigDecimal longitude;
    private final String kakaoPlaceId;
    private final String kakaoPlaceUrl;

    public RestaurantDto(Restaurant restaurant) {
        this.id = restaurant.getId();
        this.name = restaurant.getName();
        this.address = restaurant.getAddress();
        this.roadAddress = restaurant.getRoadAddress();
        this.phone = restaurant.getPhone();
        this.category = restaurant.getCategory();
        this.latitude = restaurant.getLatitude();
        this.longitude = restaurant.getLongitude();
        this.kakaoPlaceId = restaurant.getKakaoPlaceId();
        this.kakaoPlaceUrl = restaurant.getKakaoPlaceUrl();
    }
}