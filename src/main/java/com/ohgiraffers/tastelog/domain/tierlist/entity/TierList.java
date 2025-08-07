package com.ohgiraffers.tastelog.domain.tierlist.entity;

import com.ohgiraffers.tastelog.domain.member.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tier_lists")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TierList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "theme", length = 50)
    private String theme;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TierListStatus status = TierListStatus.DRAFT;

    @Column(name = "likes_count", nullable = false)
    private Integer likesCount = 0;

    @Column(name = "view_count", nullable = false)
    private Integer viewCount = 0;

    @Column(name = "comment_count", nullable = false)
    private Integer commentCount = 0;

    @Column(name = "share_count", nullable = false)
    private Integer shareCount = 0;

    @Column(name = "unique_url", length = 100, unique = true)
    private String uniqueUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @OneToMany(mappedBy = "tierList", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TierEntry> tierEntries = new ArrayList<>();

    @Builder
    public TierList(User user, String title, String description, String theme, String uniqueUrl) {
        this.user = user;
        this.title = title;
        this.description = description;
        this.theme = theme;
        this.uniqueUrl = uniqueUrl;
    }

    public enum TierListStatus {
        DRAFT, PUBLISHED, ARCHIVED
    }

    public void publish() {
        this.status = TierListStatus.PUBLISHED;
        this.publishedAt = LocalDateTime.now();
    }

    public void archive() {
        this.status = TierListStatus.ARCHIVED;
    }

    public void updateInfo(String title, String description, String theme) {
        this.title = title;
        this.description = description;
        this.theme = theme;
    }

    public void incrementViewCount() {
        this.viewCount++;
    }

    public void incrementLikesCount() {
        this.likesCount++;
    }

    public void decrementLikesCount() {
        if (this.likesCount > 0) {
            this.likesCount--;
        }
    }
}