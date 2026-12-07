package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.JobTagRequest;
import com.hirenest.ai.dto.response.JobTagResponse;
import com.hirenest.ai.service.JobTagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tag")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Job Tag Management", description = "APIs for creating, updating, deleting, and retrieving job tags.")
public class JobTagController {

    private final JobTagService jobTagService;

    @PostMapping("/create")
    @Operation(summary = "Create Job Tag", description = "Creates a new job tag with a unique slug.")
    public ResponseEntity<JobTagResponse> createTag(@RequestBody @Valid JobTagRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobTagService.createTab(request));
    }

    @GetMapping("/all")
    @Operation(summary = "Get All Job Tags", description = "Retrieves all available job tags.")
    public ResponseEntity<List<JobTagResponse>> getAllTags() {
        return ResponseEntity.ok(jobTagService.getAllTags());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Job Tag By ID", description = "Retrieves a job tag using its ID.")
    public ResponseEntity<JobTagResponse> getTagById(@Parameter(description = "Job tag ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(jobTagService.getById(id));
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Update Job Tag", description = "Updates an existing job tag using its ID.")
    public ResponseEntity<JobTagResponse> updateTag(@Parameter(description = "Job tag ID", example = "1") @PathVariable Long id, @RequestBody @Valid JobTagRequest request) {
        return ResponseEntity.ok(jobTagService.updateTag(id, request));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete Job Tag", description = "Deletes a job tag using its ID.")
    public ResponseEntity<String> deleteTag(@Parameter(description = "Job tag ID", example = "1") @PathVariable Long id) {
        jobTagService.deleteTag(id);
        return ResponseEntity.ok("Job Tag deleted successfully");
    }
}