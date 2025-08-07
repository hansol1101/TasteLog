package com.ohgiraffers.tastelog.domain.tierlist.repository;

import com.ohgiraffers.tastelog.domain.tierlist.entity.TierEntry;
import com.ohgiraffers.tastelog.domain.tierlist.entity.TierList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TierEntryRepository extends JpaRepository<TierEntry, Long> {

    List<TierEntry> findByTierListOrderByTierLevelAscPositionAsc(TierList tierList);
    
    List<TierEntry> findByTierListAndTierLevel(TierList tierList, TierEntry.TierLevel tierLevel);
    
    @Query("SELECT COUNT(te) FROM TierEntry te WHERE te.tierList = :tierList")
    Integer countByTierList(@Param("tierList") TierList tierList);
    
    void deleteByTierList(TierList tierList);
}