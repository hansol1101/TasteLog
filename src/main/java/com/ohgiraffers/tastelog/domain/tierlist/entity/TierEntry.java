package com.ohgiraffers.tastelog.domain.tierlist.entity;

import com.ohgiraffers.tastelog.domain.restaurant.entity.Restaurant;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tier_entries")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TierEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tier_list_id", nullable = false)
    private TierList tierList;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @Enumerated(EnumType.STRING)
    @Column(name = "tier_level", nullable = false)
    private TierLevel tierLevel;

    @Column(name = "position", nullable = false)
    private Integer position;

    @Column(name = "one_line_review", length = 100)
    private String oneLineReview;

    @Column(name = "detailed_review", columnDefinition = "TEXT")
    private String detailedReview;

    @Column(name = "recommended_menu", length = 200)
    private String recommendedMenu;

    @Column(name = "visit_tips", length = 500)
    private String visitTips;

    @Column(name = "has_photo", nullable = false)
    private Boolean hasPhoto = false;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Builder
    public TierEntry(TierList tierList, Restaurant restaurant, TierLevel tierLevel, 
                    Integer position, String oneLineReview, String detailedReview,
                    String recommendedMenu, String visitTips) {
        this.tierList = tierList;
        this.restaurant = restaurant;
        this.tierLevel = tierLevel;
        this.position = position;
        this.oneLineReview = oneLineReview;
        this.detailedReview = detailedReview;
        this.recommendedMenu = recommendedMenu;
        this.visitTips = visitTips;
    }

    public enum TierLevel {
        S, A, B, C, F
    }

    public void updateTier(TierLevel tierLevel, Integer position) {
        this.tierLevel = tierLevel;
        this.position = position;
    }

    public void updateReview(String oneLineReview, String detailedReview, 
                           String recommendedMenu, String visitTips) {
        this.oneLineReview = oneLineReview;
        this.detailedReview = detailedReview;
        this.recommendedMenu = recommendedMenu;
        this.visitTips = visitTips;
    }

    public void setHasPhoto(Boolean hasPhoto) {
        this.hasPhoto = hasPhoto;
    }
}