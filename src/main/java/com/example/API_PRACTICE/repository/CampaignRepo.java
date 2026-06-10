package com.example.API_PRACTICE.repository;

import com.example.API_PRACTICE.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignRepo extends JpaRepository<Campaign,Long> {


}
