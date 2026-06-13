package com.example.API_PRACTICE.service;

import com.example.API_PRACTICE.DTO.CampaignRequest;
import com.example.API_PRACTICE.entity.Campaign;
import com.example.API_PRACTICE.repository.CampaignRepo;
import com.example.API_PRACTICE.response.CursorPageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    private final CampaignRepo campaignRepo;

    public CampaignService(CampaignRepo campaignRepo){
        this.campaignRepo = campaignRepo;
    }

    public Page<Campaign> getAllCampaigns(
            int page,
            int size,
            String sortBy,
            String sortDir
    ){

        int maxSize = 50;
        int safeSize = Math.min(size, maxSize);
        int jpaPage = page - 1;
        Sort sort = sortDir
                .equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(jpaPage, safeSize, sort);
        return campaignRepo.findAll(pageable);
    }

    // return all campaigns
//    public List<Campaign> getAllCampaigns(){
//        return campaignRepo.findAll();
//    }

    // return campaign by id
    public Optional<Campaign> getCampaignById(Long id){
        return campaignRepo.findById(id);
    }

    // create campaign
    public Campaign createCampaign(CampaignRequest request){
        Campaign campaign = new Campaign();
        campaign.setName(request.getName());
        campaign.setDueDate(request.getDueDate());
        return campaignRepo.save(campaign);
    }

    // update campaign by id
    public Campaign updateCampaignById(Long id,CampaignRequest updatedCampaign){
        Campaign oldCampaign = campaignRepo.findById(id).orElseThrow(
                () -> new RuntimeException("campaign not found"));

        oldCampaign.setName(updatedCampaign.getName());
        oldCampaign.setDueDate(updatedCampaign.getDueDate());

        return campaignRepo.save(oldCampaign);
    }
    // delete campaign by id
    public void deleteCampaignById(Long id){
        if(!campaignRepo.existsById(id)){
            throw new RuntimeException("campaign not found");
        }
            campaignRepo.deleteById(id);
    }


    // cursor pagination
    public CursorPageResponse<Campaign> getnextPage(Long cursor,int size){
        Long actualCursor = (cursor == null) ? 0L : cursor;
        Pageable pageable = PageRequest.of(0,size +1);

        List<Campaign> records = campaignRepo.findNextPage(actualCursor,pageable);

        boolean hashNext = records.size() > size;

        if (hashNext){
            records = records.subList(0,size);
        }
        // calculate next cursor
        Long nextCursor = null;
        if(!records.isEmpty() && hashNext){
            nextCursor = records.get(records.size() - 1)
                    .getCampaignId();
        }

        // calculate previous cursor
        Long previousCursor = null;
        if(!records.isEmpty()){
            previousCursor = records.get(0).getCampaignId();
        }
        return new CursorPageResponse<>(
                records,nextCursor,previousCursor,hashNext,size
        );
    }


}
