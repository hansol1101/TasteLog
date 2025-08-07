package com.ohgiraffers.tastelog.domain.like.entity;

import com.ohgiraffers.tastelog.domain.member.entity.User;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tier_list_likes", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"user_id", "tier_list_id"})
       },
       indexes = {
           @Index(name = "idx_tier_list_likes_tier_list", columnList = "tier_list_id"),
           @Index(name = "idx_tier_list_likes_user", columnList = "user_id"),
           @Index(name = "idx_tier_list_likes_created_at", columnList = "created_at")
       })
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TierListLike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tier_list_id", nullable = false)
    private TierList tierList;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Builder
    public TierListLike(User user, TierList tierList) {
        this.user = user;
        this.tierList = tierList;
    }
}