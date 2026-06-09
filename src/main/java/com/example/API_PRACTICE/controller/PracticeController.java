package com.example.API_PRACTICE.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1")
@Tag(name = "Fruits API",
      description = "this is fruits API")
public class PracticeController {


    @Operation(summary = "Get all fruits",
    description = "Returns a list of all available fruits")
    @ApiResponse(responseCode = "200",
    description = "Successfully retrived the list")
    @GetMapping("/fruits")
    public List<String> getFruits(){
        return List.of("Apple","Pineapple","Watermelons","Banana");
    }

    @Operation(
            summary = "Get fruit by name",
            description = "Returns a single fruit by its name"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fruit found"),
            @ApiResponse(responseCode = "404", description = "Fruit not found")
    })
    @GetMapping("/fruits/{name}")
    public String getFruitByName(
            @Parameter(description = "Name of the fruit")
            @PathVariable String name) {
        return "You requested: " + name;
    }
}
