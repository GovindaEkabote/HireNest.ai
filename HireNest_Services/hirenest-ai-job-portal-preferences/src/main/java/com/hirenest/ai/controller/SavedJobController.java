package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.SavedJobRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.SavedJobResponse;
import com.hirenest.ai.service.SavedJobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/preferences")
@RequiredArgsConstructor
public class SavedJobController {

    private final SavedJobService savedJobService;

    @PostMapping("/save-job")
    public ResponseEntity<SavedJobResponse> save(
           @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid SavedJobRequest request
    ) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedJobService.saveJob(candidateId, request));
    }


    @GetMapping
    public ResponseEntity<List<SavedJobResponse>> getSavedJobs(
            @RequestHeader("X-User-Id") Long candidateId
    ) {
        return ResponseEntity.ok(savedJobService.getSavedJobs(candidateId));
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> isSaved(
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestParam Long jobId
    ) {
        return ResponseEntity.ok(savedJobService.isSaved(candidateId,jobId));
    }

    @DeleteMapping("/{savedJobId}")
    public ResponseEntity<APIResponse> unSavedJob(
            @RequestHeader("X-User-Id") Long candidateId,
            @PathVariable Long savedJobId
    ) throws Exception {
        savedJobService.unSavedJob(candidateId,savedJobId);
       return ResponseEntity.ok(new APIResponse("Job removed successfully", true));
    }

}
