package com.example.API_PRACTICE.controller;

import com.example.API_PRACTICE.DTO.CampaignRequest;
import com.example.API_PRACTICE.entity.Campaign;
import com.example.API_PRACTICE.response.CursorPageResponse;
import com.example.API_PRACTICE.response.PageResponse;
import com.example.API_PRACTICE.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "api/v1", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "campaigns APIs"
, description = "campaigns project APIs")
public class CampaignsController {

    private final CampaignService campaignService;

    public CampaignsController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @Operation(
            summary = "Get all campaigns with pagination",
            description = "Page starts from 1"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Campaigns retrieved"),
            @ApiResponse(responseCode = "500",
                    description = "Server error")
    })
    @GetMapping(
            value = "/campaigns",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<com.example.API_PRACTICE.response.ApiResponse<PageResponse<Campaign>>> getAll(

            @Parameter(description = "Page number starts from 1")
            @RequestParam(defaultValue = "1")
            int page,

            @Parameter(description = "Number of records per page")
            @RequestParam(defaultValue = "10")
            int size,

            @Parameter(description = "Sort by field name")
            @RequestParam(defaultValue = "campaignId")
            String sortBy,

            @Parameter(description = "Sort direction asc or desc")
            @RequestParam(defaultValue = "asc")
            String sortDir) {

        // Get paginated data
        Page<Campaign> campaignPage =
                campaignService.getAllCampaigns(
                        page, size, sortBy, sortDir
                );

        // Build PageResponse
        // ✅ Show client their page number
        //    NOT the JPA internal number!
        PageResponse<Campaign> pageResponse =
                new PageResponse<>(
                        campaignPage.getContent(),
                        page,                               // ← Client page (1,2,3)
                        campaignPage.getTotalPages(),
                        campaignPage.getTotalElements(),
                        campaignPage.getSize(),
                        campaignPage.isFirst(),
                        campaignPage.isLast(),
                        campaignPage.hasNext(),
                        campaignPage.hasPrevious()
                );

        // Wrap in ApiResponse
        com.example.API_PRACTICE.response.ApiResponse<PageResponse<Campaign>> apiResponse =
                new com.example.API_PRACTICE.response.ApiResponse<>(pageResponse);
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
    public ResponseEntity<com.example.API_PRACTICE.response.ApiResponse<Campaign>> create(@RequestBody CampaignRequest campaign){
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
    public ResponseEntity<Campaign> updateById(@PathVariable Long id,@RequestBody CampaignRequest campaign){

        return ResponseEntity.status(HttpStatus.valueOf(200)).body(campaignService.updateCampaignById(id,campaign));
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


    @Operation(summary = "Get campaigns using cursor-based pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request Succeeded"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/campaigns/cursor")
    public ResponseEntity<com.example.API_PRACTICE.response.ApiResponse<CursorPageResponse<Campaign>>> getCursor(
            @Parameter(description = "Cursor - ID of last record from previous page.")
            @RequestParam(required = false)
            Long cursor,
            @Parameter(description = "Number of records per page")
            @RequestParam(defaultValue = "10")
            int size
    ){
        CursorPageResponse<Campaign> result = campaignService.getnextPage(cursor, size);
        return ResponseEntity.ok(new com.example.API_PRACTICE.response.ApiResponse<>(result));
    }
}


