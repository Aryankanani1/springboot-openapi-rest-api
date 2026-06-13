package com.example.API_PRACTICE.repository;

import com.example.API_PRACTICE.entity.Campaign;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CampaignRepo extends JpaRepository<Campaign,Long> {

    Page<Campaign> findAll(Pageable pageable);

    @Query("SELECT c FROM Campaign c WHERE c.campaignId > :cursor ORDER BY c.campaignId ASC")
    List<Campaign> findNextPage(
            @Param("cursor") Long cursor,
            Pageable pageable
    );

    @Query("SELECT c FROM Campaign c WHERE c.campaignId < :cursor ORDER BY c.campaignId DESC")
    List<Campaign> findPreviousPage(
            @Param("cursor") Long cursor,
            Pageable pageable
    );

}
