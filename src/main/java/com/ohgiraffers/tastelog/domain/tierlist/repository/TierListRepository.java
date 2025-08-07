package com.ohgiraffers.tastelog.domain.tierlist.repository;

import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import com.ohgiraffers.tastelog.domain.member.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TierListRepository extends JpaRepository<TierList, Long> {

    Optional<TierList> findByUniqueUrl(String uniqueUrl);
    
    List<TierList> findByUserAndStatus(User user, TierList.TierListStatus status);
    
    @Query("SELECT t FROM TierList t WHERE t.status = :status ORDER BY t.likesCount DESC")
    Page<TierList> findByStatusOrderByLikesCountDesc(@Param("status") TierList.TierListStatus status, Pageable pageable);
    
    @Query("SELECT t FROM TierList t WHERE t.status = :status ORDER BY t.createdAt DESC")
    Page<TierList> findByStatusOrderByCreatedAtDesc(@Param("status") TierList.TierListStatus status, Pageable pageable);
    
    @Query("SELECT t FROM TierList t WHERE t.status = 'PUBLISHED' AND (t.title LIKE %:keyword% OR t.description LIKE %:keyword% OR t.theme LIKE %:keyword%)")
    Page<TierList> findPublishedByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT t FROM TierList t WHERE t.user = :user ORDER BY t.updatedAt DESC")
    Page<TierList> findByUserOrderByUpdatedAtDesc(@Param("user") User user, Pageable pageable);
    
    List<TierList> findByThemeAndStatus(String theme, TierList.TierListStatus status);
    
    boolean existsByUniqueUrl(String uniqueUrl);
}