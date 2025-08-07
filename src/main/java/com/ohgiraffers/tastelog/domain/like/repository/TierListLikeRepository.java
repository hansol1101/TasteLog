package com.ohgiraffers.tastelog.domain.like.repository;

import com.ohgiraffers.tastelog.domain.like.entity.TierListLike;
import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TierListLikeRepository extends JpaRepository<TierListLike, Long> {

    Optional<TierListLike> findByUserAndTierList(User user, TierList tierList);
    
    boolean existsByUserAndTierList(User user, TierList tierList);
    
    @Query("SELECT COUNT(l) FROM TierListLike l WHERE l.tierList = :tierList")
    Integer countByTierList(@Param("tierList") TierList tierList);
    
    @Query("SELECT l.tierList FROM TierListLike l WHERE l.user = :user ORDER BY l.createdAt DESC")
    Page<TierList> findLikedTierListsByUser(@Param("user") User user, Pageable pageable);
    
    @Query("SELECT l FROM TierListLike l WHERE l.tierList = :tierList ORDER BY l.createdAt DESC")
    Page<TierListLike> findByTierListOrderByCreatedAtDesc(@Param("tierList") TierList tierList, Pageable pageable);
    
    void deleteByUserAndTierList(User user, TierList tierList);
    
    // 주간 인기 티어리스트를 위한 쿼리 (7일간)
    @Query("SELECT l.tierList, COUNT(l) as likeCount FROM TierListLike l " +
           "WHERE l.createdAt >= :weekAgo " +
           "GROUP BY l.tierList " +
           "ORDER BY COUNT(l) DESC")
    List<Object[]> findWeeklyPopularTierLists(@Param("weekAgo") LocalDateTime weekAgo, Pageable pageable);
    
    // 월간 인기 티어리스트를 위한 쿼리 (30일간)
    @Query("SELECT l.tierList, COUNT(l) as likeCount FROM TierListLike l " +
           "WHERE l.createdAt >= :monthAgo " +
           "GROUP BY l.tierList " +
           "ORDER BY COUNT(l) DESC")
    List<Object[]> findMonthlyPopularTierLists(@Param("monthAgo") LocalDateTime monthAgo, Pageable pageable);
}