package com.ohgiraffers.tastelog.domain.tierlist.controller;

import com.ohgiraffers.tastelog.domain.tierlist.dto.*;
import com.ohgiraffers.tastelog.domain.tierlist.service.TierListService;
import com.ohgiraffers.tastelog.global.auth.AuthenticationHelper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tier-lists")
@RequiredArgsConstructor
public class TierListController {

    private final TierListService tierListService;
    private final AuthenticationHelper authHelper;

    @PostMapping
    public ResponseEntity<TierListResponseDto> createTierList(
            @Valid @RequestBody TierListCreateRequestDto requestDto) {
        try {
            Long userId = authHelper.getCurrentUserId();
            TierListResponseDto response = tierListService.createTierList(userId, requestDto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/with-entries")
    public ResponseEntity<TierListResponseDto> createTierListWithEntries(
            @Valid @RequestBody TierListWithEntriesRequestDto requestDto) {
        try {
            Long userId = authHelper.getCurrentUserId();
            TierListResponseDto response = tierListService.createTierListWithEntries(userId, requestDto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{tierListId}")
    public ResponseEntity<TierListResponseDto> getTierListById(@PathVariable Long tierListId) {
        try {
            tierListService.incrementViewCount(tierListId);
            TierListResponseDto response = tierListService.getTierListById(tierListId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/url/{uniqueUrl}")
    public ResponseEntity<TierListResponseDto> getTierListByUniqueUrl(@PathVariable String uniqueUrl) {
        try {
            TierListResponseDto response = tierListService.getTierListByUniqueUrl(uniqueUrl);
            tierListService.incrementViewCount(response.getId());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{tierListId}")
    public ResponseEntity<TierListResponseDto> updateTierList(
            @PathVariable Long tierListId,
            @Valid @RequestBody TierListUpdateRequestDto requestDto) {
        try {
            Long userId = authHelper.getCurrentUserId();
            TierListResponseDto response = tierListService.updateTierList(userId, tierListId, requestDto);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{tierListId}")
    public ResponseEntity<Void> deleteTierList(
            @PathVariable Long tierListId) {
        try {
            Long userId = authHelper.getCurrentUserId();
            tierListService.deleteTierList(userId, tierListId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{tierListId}/publish")
    public ResponseEntity<TierListResponseDto> publishTierList(
            @PathVariable Long tierListId) {
        try {
            Long userId = authHelper.getCurrentUserId();
            TierListResponseDto response = tierListService.publishTierList(userId, tierListId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{tierListId}/archive")
    public ResponseEntity<TierListResponseDto> archiveTierList(
            @PathVariable Long tierListId) {
        try {
            Long userId = authHelper.getCurrentUserId();
            TierListResponseDto response = tierListService.archiveTierList(userId, tierListId);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/popular")
    public ResponseEntity<Page<TierListResponseDto>> getPopularTierLists(
            @PageableDefault(size = 10) Pageable pageable) {
        Page<TierListResponseDto> response = tierListService.getPublishedTierListsOrderByLikes(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/recent")
    public ResponseEntity<Page<TierListResponseDto>> getRecentTierLists(
            @PageableDefault(size = 10) Pageable pageable) {
        Page<TierListResponseDto> response = tierListService.getPublishedTierListsOrderByCreatedAt(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TierListResponseDto>> searchTierLists(
            @RequestParam String keyword,
            @PageableDefault(size = 10) Pageable pageable) {
        Page<TierListResponseDto> response = tierListService.searchTierLists(keyword, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my")
    public ResponseEntity<Page<TierListResponseDto>> getMyTierLists(
            @PageableDefault(size = 10) Pageable pageable) {
        try {
            Long userId = authHelper.getCurrentUserId();
            Page<TierListResponseDto> response = tierListService.getUserTierLists(userId, pageable);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}