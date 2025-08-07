package com.ohgiraffers.tastelog.domain.restaurant.repository;

import com.ohgiraffers.tastelog.domain.restaurant.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    Optional<Restaurant> findByKakaoPlaceId(String kakaoPlaceId);
    
    List<Restaurant> findByNameContaining(String name);
    
    List<Restaurant> findByCategory(String category);
    
    @Query("SELECT r FROM Restaurant r WHERE r.address LIKE %:keyword% OR r.name LIKE %:keyword%")
    List<Restaurant> findByAddressOrNameContaining(@Param("keyword") String keyword);
}