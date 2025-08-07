package com.ohgiraffers.tastelog.domain.like.controller;

import com.ohgiraffers.tastelog.domain.like.dto.LikeResponseDto;
import com.ohgiraffers.tastelog.domain.like.dto.LikeStatusDto;
import com.ohgiraffers.tastelog.domain.like.service.TierListLikeService;
import com.ohgiraffers.tastelog.domain.tierlist.dto.TierListResponseDto;
import com.ohgiraffers.tastelog.global.auth.AuthenticationHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class TierListLikeController {

    private final TierListLikeService tierListLikeService;
    private final AuthenticationHelper authHelper;

    @PostMapping("/tier-lists/{tierListId}")
    public ResponseEntity<LikeResponseDto> toggleLike(@PathVariable Long tierListId) {
        try {
            Long userId = authHelper.getCurrentUserId();
            LikeResponseDto response = tierListLikeService.toggleLike(userId, tierListId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/tier-lists/{tierListId}/status")
    public ResponseEntity<LikeStatusDto> getLikeStatus(@PathVariable Long tierListId) {
        try {
            Long userId = authHelper.getCurrentUserIdOrNull(); // 비로그인 사용자도 조회 가능
            LikeStatusDto response = tierListLikeService.getLikeStatus(userId, tierListId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/my/tier-lists")
    public ResponseEntity<Page<TierListResponseDto>> getMyLikedTierLists(
            @PageableDefault(size = 10) Pageable pageable) {
        try {
            Long userId = authHelper.getCurrentUserId();
            Page<TierListResponseDto> response = tierListLikeService.getUserLikedTierLists(userId, pageable);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/tier-lists/weekly-popular")
    public ResponseEntity<List<TierListResponseDto>> getWeeklyPopularTierLists(
            @RequestParam(defaultValue = "10") int limit) {
        if (limit > 100) limit = 100; // 최대 제한
        
        List<TierListResponseDto> response = tierListLikeService.getWeeklyPopularTierLists(limit);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tier-lists/monthly-popular")
    public ResponseEntity<List<TierListResponseDto>> getMonthlyPopularTierLists(
            @RequestParam(defaultValue = "10") int limit) {
        if (limit > 100) limit = 100; // 최대 제한
        
        List<TierListResponseDto> response = tierListLikeService.getMonthlyPopularTierLists(limit);
        return ResponseEntity.ok(response);
    }
}