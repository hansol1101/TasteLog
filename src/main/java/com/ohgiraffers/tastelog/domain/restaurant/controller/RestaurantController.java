package com.ohgiraffers.tastelog.domain.restaurant.controller;

import com.ohgiraffers.tastelog.domain.restaurant.dto.RestaurantDto;
import com.ohgiraffers.tastelog.domain.restaurant.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantRepository restaurantRepository;

    @GetMapping
    public ResponseEntity<List<RestaurantDto>> getAllRestaurants() {
        List<RestaurantDto> restaurants = restaurantRepository.findAll()
                .stream()
                .map(RestaurantDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(restaurants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> getRestaurantById(@PathVariable Long id) {
        return restaurantRepository.findById(id)
                .map(restaurant -> ResponseEntity.ok(new RestaurantDto(restaurant)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<RestaurantDto>> searchRestaurants(@RequestParam String keyword) {
        List<RestaurantDto> restaurants = restaurantRepository.findByAddressOrNameContaining(keyword)
                .stream()
                .map(RestaurantDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(restaurants);
    }
}