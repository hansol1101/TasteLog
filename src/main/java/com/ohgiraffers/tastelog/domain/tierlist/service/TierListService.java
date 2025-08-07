package com.ohgiraffers.tastelog.domain.tierlist.service;

import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.member.repository.UserRepository;
import com.ohgiraffers.tastelog.domain.restaurant.entity.Restaurant;
import com.ohgiraffers.tastelog.domain.restaurant.repository.RestaurantRepository;
import com.ohgiraffers.tastelog.domain.tierlist.dto.*;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierEntry;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import com.ohgiraffers.tastelog.domain.tierlist.repository.TierEntryRepository;
import com.ohgiraffers.tastelog.domain.tierlist.repository.TierListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TierListService {

    private final TierListRepository tierListRepository;
    private final TierEntryRepository tierEntryRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;

    @Transactional
    public TierListResponseDto createTierList(Long userId, TierListCreateRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. 사용자 ID: " + userId));

        String uniqueUrl = generateUniqueUrl(requestDto.getTitle());

        TierList tierList = TierList.builder()
                .user(user)
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .theme(requestDto.getTheme())
                .uniqueUrl(uniqueUrl)
                .build();

        TierList savedTierList = tierListRepository.save(tierList);
        return new TierListResponseDto(savedTierList);
    }

    @Transactional
    public TierListResponseDto createTierListWithEntries(Long userId, TierListWithEntriesRequestDto requestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. 사용자 ID: " + userId));

        String uniqueUrl = generateUniqueUrl(requestDto.getTitle());

        TierList tierList = TierList.builder()
                .user(user)
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .theme(requestDto.getTheme())
                .uniqueUrl(uniqueUrl)
                .build();

        TierList savedTierList = tierListRepository.save(tierList);

        for (TierEntryCreateRequestDto entryDto : requestDto.getTierEntries()) {
            Restaurant restaurant = restaurantRepository.findById(entryDto.getRestaurantId())
                    .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 레스토랑입니다: " + entryDto.getRestaurantId()));

            TierEntry tierEntry = TierEntry.builder()
                    .tierList(savedTierList)
                    .restaurant(restaurant)
                    .tierLevel(entryDto.getTierLevel())
                    .position(entryDto.getPosition())
                    .oneLineReview(entryDto.getOneLineReview())
                    .detailedReview(entryDto.getDetailedReview())
                    .recommendedMenu(entryDto.getRecommendedMenu())
                    .visitTips(entryDto.getVisitTips())
                    .build();

            tierEntryRepository.save(tierEntry);
        }

        return getTierListById(savedTierList.getId());
    }

    public TierListResponseDto getTierListById(Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        return new TierListResponseDto(tierList);
    }

    public TierListResponseDto getTierListByUniqueUrl(String uniqueUrl) {
        TierList tierList = tierListRepository.findByUniqueUrl(uniqueUrl)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        return new TierListResponseDto(tierList);
    }

    @Transactional
    public TierListResponseDto updateTierList(Long userId, Long tierListId, TierListUpdateRequestDto requestDto) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        if (!tierList.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("수정 권한이 없습니다.");
        }

        tierList.updateInfo(requestDto.getTitle(), requestDto.getDescription(), requestDto.getTheme());

        return new TierListResponseDto(tierList);
    }

    @Transactional
    public void deleteTierList(Long userId, Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        if (!tierList.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("삭제 권한이 없습니다.");
        }

        tierListRepository.delete(tierList);
    }

    @Transactional
    public TierListResponseDto publishTierList(Long userId, Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        if (!tierList.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("발행 권한이 없습니다.");
        }

        tierList.publish();
        return new TierListResponseDto(tierList);
    }

    @Transactional
    public TierListResponseDto archiveTierList(Long userId, Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        if (!tierList.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("보관 권한이 없습니다.");
        }

        tierList.archive();
        return new TierListResponseDto(tierList);
    }

    @Transactional
    public void incrementViewCount(Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        tierList.incrementViewCount();
    }

    public Page<TierListResponseDto> getPublishedTierListsOrderByLikes(Pageable pageable) {
        return tierListRepository.findByStatusOrderByLikesCountDesc(TierList.TierListStatus.PUBLISHED, pageable)
                .map(TierListResponseDto::new);
    }

    public Page<TierListResponseDto> getPublishedTierListsOrderByCreatedAt(Pageable pageable) {
        return tierListRepository.findByStatusOrderByCreatedAtDesc(TierList.TierListStatus.PUBLISHED, pageable)
                .map(TierListResponseDto::new);
    }

    public Page<TierListResponseDto> searchTierLists(String keyword, Pageable pageable) {
        return tierListRepository.findPublishedByKeyword(keyword, pageable)
                .map(TierListResponseDto::new);
    }

    public Page<TierListResponseDto> getUserTierLists(Long userId, Pageable pageable) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        return tierListRepository.findByUserOrderByUpdatedAtDesc(user, pageable)
                .map(TierListResponseDto::new);
    }

    private String generateUniqueUrl(String title) {
        String baseUrl = title.toLowerCase()
                .replaceAll("[^a-z0-9가-힣]", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");

        if (baseUrl.length() > 50) {
            baseUrl = baseUrl.substring(0, 50);
        }

        String uniqueUrl = baseUrl;
        int counter = 1;

        while (tierListRepository.existsByUniqueUrl(uniqueUrl)) {
            uniqueUrl = baseUrl + "-" + counter;
            counter++;
        }

        if (uniqueUrl.isEmpty()) {
            uniqueUrl = "tierlist-" + UUID.randomUUID().toString().substring(0, 8);
        }

        return uniqueUrl;
    }
}