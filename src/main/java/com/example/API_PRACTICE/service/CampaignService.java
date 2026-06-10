package com.example.API_PRACTICE.service;

import com.example.API_PRACTICE.entity.Campaign;
import com.example.API_PRACTICE.repository.CampaignRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    private final CampaignRepo campaignRepo;

    public CampaignService(CampaignRepo campaignRepo){
        this.campaignRepo = campaignRepo;
    }

    // return all campaigns
    public List<Campaign> getAllCampaigns(){
        return campaignRepo.findAll();
    }

    // return campaign by id
    public Optional<Campaign> getCampaignById(Long id){
        return campaignRepo.findById(id);
    }

    // create campaign
    public Campaign createCampaign(Campaign campaign){
        return campaignRepo.save(campaign);
    }

    // update campaign by id
    public Campaign updateCampaignById(Long id,Campaign updatedCampaign){
        Campaign oldCampaign = campaignRepo.findById(id).orElseThrow(
                () -> new RuntimeException("campaign not found"));

        oldCampaign.setName(updatedCampaign.getName());
        oldCampaign.setDueDate(updatedCampaign.getDueDate());

        return campaignRepo.save(updatedCampaign);
    }
    // delete campaign by id
    public void deleteCampaignById(Long id){
        if(!campaignRepo.existsById(id)){
            throw new RuntimeException("campaign not found");
        }
            campaignRepo.deleteById(id);
    }
}
