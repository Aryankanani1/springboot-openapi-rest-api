package com.example.API_PRACTICE.controller;

import com.example.API_PRACTICE.entity.Campaign;
import com.example.API_PRACTICE.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "api/v1",
        produces={ MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
                }
)
@Tag(name = "campaigns APIs"
, description = "campaigns project APIs")
public class CampaignsController {

    private final CampaignService campaignService;

    public CampaignsController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @Operation(summary = "get all the campaigns")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request Succeeded"),
            @ApiResponse(responseCode = "204", description = "Request Succeeded but nothing to return"),
            @ApiResponse(responseCode = "500" , description = "internal server error")
    })
    @GetMapping("/campaigns")
    public ResponseEntity<com.example.API_PRACTICE.response.ApiResponse<List<Campaign>>>getAll() {
        List<Campaign> campaigns = campaignService.getAllCampaigns();
        com.example.API_PRACTICE.response.ApiResponse<List<Campaign>> apiResponse = new com.example.API_PRACTICE.response.ApiResponse<>(campaigns);
       return ResponseEntity.ok(apiResponse);
    }

    @Operation(summary = "get all campaigns by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request Succeeded"),
            @ApiResponse(responseCode = "204", description = "Request Succeeded but nothing to return"),
            @ApiResponse(responseCode = "404", description = "resources not found"),
            @ApiResponse(responseCode = "500" , description = "internal server error")
    })
    @GetMapping("/campaigns/{id}")
    public ResponseEntity<Campaign> getById(@PathVariable Long id){
        return campaignService.getCampaignById(id).map(ResponseEntity :: ok).orElse(
                ResponseEntity.notFound().build());
    }

    @Operation(summary = "creates the campaigns")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Resource created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "500" , description = "internal server error")
    })
    @PostMapping("/campaigns")
    public ResponseEntity<com.example.API_PRACTICE.response.ApiResponse<Campaign>> create(@RequestBody  Campaign campaign){
        Campaign created = campaignService.createCampaign(campaign);
        com.example.API_PRACTICE.response.ApiResponse<Campaign> apiResponse = new com.example.API_PRACTICE.response.ApiResponse<>(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @Operation(summary = "update campaigns by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request Succeeded"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "Resource not found"),
            @ApiResponse(responseCode = "500" , description = "internal server error")
    })
    @PutMapping("/campaigns/{id}")
    public ResponseEntity<Campaign> updateById(@PathVariable Long id,@RequestBody Campaign campaign){

        return ResponseEntity.ok(campaignService.updateCampaignById(id,campaign));
    }

    @Operation(summary = "delete campaigns by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Request Succeeded but nothing to return"),
            @ApiResponse(responseCode = "404", description = "Resource not found"),
            @ApiResponse(responseCode = "500" , description = "internal server error")
    })
    @DeleteMapping("/campaigns/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
       campaignService.deleteCampaignById(id);
       return ResponseEntity.status(204).build();
    }
}


