package com.example.api.controller;

import com.example.api.entity.Organisation;
import com.example.api.service.OrganisationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/organisations")
@RequiredArgsConstructor
@Validated
@Tag(name = "Organisation Management", description = "APIs for managing organisations - create, read, update, delete and search operations")
public class OrganisationController {
    
    private final OrganisationService organisationService;
    
    @GetMapping
    @Operation(summary = "Get all organisations", 
               description = "Retrieve a list of all organisations in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved list of organisations",
                     content = @Content(mediaType = "application/json",
                                       schema = @Schema(implementation = Organisation.class)))
    })
    public ResponseEntity<List<Organisation>> getAllOrganisations() {
        List<Organisation> organisations = organisationService.getAllOrganisations();
        return ResponseEntity.ok(organisations);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get organisation by ID", 
               description = "Retrieve a specific organisation by its unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved the organisation",
                     content = @Content(mediaType = "application/json",
                                       schema = @Schema(implementation = Organisation.class))),
        @ApiResponse(responseCode = "404", 
                     description = "Organisation not found",
                     content = @Content)
    })
    public ResponseEntity<Organisation> getOrganisationById(
            @Parameter(description = "ID of the organisation to retrieve", required = true)
            @PathVariable Long id) {
        Organisation organisation = organisationService.getOrganisationById(id);
        return ResponseEntity.ok(organisation);
    }
    
    @PostMapping
    @Operation(summary = "Create a new organisation", 
               description = "Create a new organisation with the provided details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", 
                     description = "Organisation created successfully",
                     content = @Content(mediaType = "application/json",
                                       schema = @Schema(implementation = Organisation.class))),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid input data",
                     content = @Content)
    })
    public ResponseEntity<Organisation> createOrganisation(
            @Parameter(description = "Organisation details to create", required = true)
            @Valid @RequestBody Organisation organisation) {
        Organisation createdOrganisation = organisationService.createOrganisation(organisation);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrganisation);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update an existing organisation", 
               description = "Update an existing organisation with new details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Organisation updated successfully",
                     content = @Content(mediaType = "application/json",
                                       schema = @Schema(implementation = Organisation.class))),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid input data",
                     content = @Content),
        @ApiResponse(responseCode = "404", 
                     description = "Organisation not found",
                     content = @Content)
    })
    public ResponseEntity<Organisation> updateOrganisation(
            @Parameter(description = "ID of the organisation to update", required = true)
            @PathVariable Long id,
            @Parameter(description = "Updated organisation details", required = true)
            @Valid @RequestBody Organisation organisationDetails) {
        Organisation updatedOrganisation = organisationService.updateOrganisation(id, organisationDetails);
        return ResponseEntity.ok(updatedOrganisation);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an organisation", 
               description = "Delete an organisation by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", 
                     description = "Organisation deleted successfully"),
        @ApiResponse(responseCode = "404", 
                     description = "Organisation not found",
                     content = @Content)
    })
    public ResponseEntity<Void> deleteOrganisation(
            @Parameter(description = "ID of the organisation to delete", required = true)
            @PathVariable Long id) {
        organisationService.deleteOrganisation(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search organisations", 
               description = "Search for organisations based on various criteria including name, industry, or minimum number of employees. If no criteria provided, returns all organisations.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", 
                     description = "Successfully retrieved matching organisations",
                     content = @Content(mediaType = "application/json",
                                       schema = @Schema(implementation = Organisation.class))),
        @ApiResponse(responseCode = "400", 
                     description = "Invalid search parameters",
                     content = @Content)
    })
    public ResponseEntity<List<Organisation>> searchOrganisations(
            @Parameter(description = "Search by organisation name (exact match)")
            @RequestParam(required = false) String name,
            @Parameter(description = "Filter by industry type")
            @RequestParam(required = false) String industry,
            @Parameter(description = "Find organisations with at least this many employees")
            @RequestParam(required = false) Integer minEmployees) {
        
        if (name != null) {
            return organisationService.findByName(name)
                    .map(org -> ResponseEntity.ok(List.of(org)))
                    .orElse(ResponseEntity.ok(List.of()));
        } else if (industry != null) {
            return ResponseEntity.ok(organisationService.findByIndustry(industry));
        } else if (minEmployees != null) {
            return ResponseEntity.ok(organisationService.findLargeOrganisations(minEmployees));
        }
        
        return ResponseEntity.ok(organisationService.getAllOrganisations());
    }
}
