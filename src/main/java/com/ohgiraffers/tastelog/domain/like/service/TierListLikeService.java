package com.ohgiraffers.tastelog.domain.like.service;

import com.ohgiraffers.tastelog.domain.like.dto.LikeResponseDto;
import com.ohgiraffers.tastelog.domain.like.dto.LikeStatusDto;
import com.ohgiraffers.tastelog.domain.like.entity.TierListLike;
import com.ohgiraffers.tastelog.domain.like.repository.TierListLikeRepository;
import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.member.repository.UserRepository;
import com.ohgiraffers.tastelog.domain.tierlist.dto.TierListResponseDto;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import com.ohgiraffers.tastelog.domain.tierlist.repository.TierListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TierListLikeService {

    private final TierListLikeRepository tierListLikeRepository;
    private final TierListRepository tierListRepository;
    private final UserRepository userRepository;

    @Transactional
    public LikeResponseDto toggleLike(Long userId, Long tierListId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));
        
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        Optional<TierListLike> existingLike = tierListLikeRepository.findByUserAndTierList(user, tierList);

        if (existingLike.isPresent()) {
            // 좋아요 취소
            tierListLikeRepository.delete(existingLike.get());
            tierList.decrementLikesCount();
            
            Integer currentLikesCount = tierListLikeRepository.countByTierList(tierList);
            return LikeResponseDto.unliked(currentLikesCount);
        } else {
            // 좋아요 추가
            TierListLike newLike = TierListLike.builder()
                    .user(user)
                    .tierList(tierList)
                    .build();
            
            tierListLikeRepository.save(newLike);
            tierList.incrementLikesCount();
            
            Integer currentLikesCount = tierListLikeRepository.countByTierList(tierList);
            return LikeResponseDto.liked(currentLikesCount);
        }
    }

    public LikeStatusDto getLikeStatus(Long userId, Long tierListId) {
        if (userId == null) {
            TierList tierList = tierListRepository.findById(tierListId)
                    .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));
            
            Integer likesCount = tierListLikeRepository.countByTierList(tierList);
            return new LikeStatusDto(false, likesCount);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));
        
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        boolean isLiked = tierListLikeRepository.existsByUserAndTierList(user, tierList);
        Integer likesCount = tierListLikeRepository.countByTierList(tierList);

        return new LikeStatusDto(isLiked, likesCount);
    }

    public Page<TierListResponseDto> getUserLikedTierLists(Long userId, Pageable pageable) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        return tierListLikeRepository.findLikedTierListsByUser(user, pageable)
                .map(TierListResponseDto::new);
    }

    public List<TierListResponseDto> getWeeklyPopularTierLists(int limit) {
        LocalDateTime weekAgo = LocalDateTime.now().minusDays(7);
        Pageable pageable = Pageable.ofSize(limit);
        
        List<Object[]> results = tierListLikeRepository.findWeeklyPopularTierLists(weekAgo, pageable);
        
        return results.stream()
                .map(result -> new TierListResponseDto((TierList) result[0]))
                .collect(Collectors.toList());
    }

    public List<TierListResponseDto> getMonthlyPopularTierLists(int limit) {
        LocalDateTime monthAgo = LocalDateTime.now().minusDays(30);
        Pageable pageable = Pageable.ofSize(limit);
        
        List<Object[]> results = tierListLikeRepository.findMonthlyPopularTierLists(monthAgo, pageable);
        
        return results.stream()
                .map(result -> new TierListResponseDto((TierList) result[0]))
                .collect(Collectors.toList());
    }

    @Transactional
    public void syncLikesCount(Long tierListId) {
        TierList tierList = tierListRepository.findById(tierListId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 티어리스트입니다."));

        Integer actualLikesCount = tierListLikeRepository.countByTierList(tierList);
        
        // TierList 엔티티의 likesCount 필드를 실제 좋아요 수와 동기화
        // 이 메서드는 데이터 정합성 체크용으로 사용
        if (!actualLikesCount.equals(tierList.getLikesCount())) {
            // 실제로는 TierList 엔티티에 setLikesCount 메서드를 추가하거나
            // 직접 쿼리로 업데이트해야 함
            System.out.println("좋아요 수 불일치 감지: 실제=" + actualLikesCount + ", 캐시=" + tierList.getLikesCount());
        }
    }
}