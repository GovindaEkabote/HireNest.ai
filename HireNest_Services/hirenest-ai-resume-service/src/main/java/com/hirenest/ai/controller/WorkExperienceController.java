package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.WorkExperienceResponse;
import com.hirenest.ai.service.WorkExperienceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/{resumeId}/work-experience")
@RequiredArgsConstructor
public class WorkExperienceController {

    private final WorkExperienceService workExperienceService;

    @PostMapping
    public ResponseEntity<WorkExperienceResponse> createWorkExperience(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid WorkExperienceRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workExperienceService.addWorkExperience(resumeId,candidateId,request));
    }

    @GetMapping
    public ResponseEntity<List<WorkExperienceResponse>> getWorkExperience(
            @PathVariable Long resumeId
    ){
        return ResponseEntity.ok(workExperienceService.getWorkExperiences(resumeId));
    }

    @PutMapping("/{workExperienceId}")
    public ResponseEntity<WorkExperienceResponse>updateWorkExperience(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @PathVariable Long workExperienceId,
            @RequestBody @Valid WorkExperienceRequest request){
        return ResponseEntity.ok(
                workExperienceService.updateWorkExperience
                        (resumeId,candidateId, workExperienceId,request)
        );
    }

    @DeleteMapping("/{workExperienceId}")
    public ResponseEntity<APIResponse> deleteWorkExperience(
            @PathVariable Long resumeId,
            @PathVariable Long workExperienceId,
            @RequestHeader("User-X-Id") Long candidateId
    ){
        workExperienceService.deleteWorkExperience(resumeId, workExperienceId, candidateId);
       return ResponseEntity.ok(
               new APIResponse("Work Experience Deleted Successfully", true)
       );

    }

}
