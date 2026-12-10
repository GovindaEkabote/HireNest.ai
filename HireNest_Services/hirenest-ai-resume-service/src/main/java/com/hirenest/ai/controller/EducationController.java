package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.EducationResponse;
import com.hirenest.ai.dto.response.WorkExperienceResponse;
import com.hirenest.ai.service.EducationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/{resumeId}/education")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService educationService;

    @PostMapping
    public ResponseEntity<EducationResponse> createWorkExperience(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid EducationRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(educationService.create(resumeId,candidateId,request));
    }

    @GetMapping
    public ResponseEntity<List<EducationResponse>> getWorkExperience(
            @PathVariable Long resumeId
    ){
        return ResponseEntity.ok(educationService.getEducationDetails(resumeId));
    }

    @PutMapping("/{educationId}")
    public ResponseEntity<EducationResponse>updateEducation(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @PathVariable Long educationId,
            @RequestBody @Valid EducationRequest request){
        return ResponseEntity.ok(
                educationService.updateEducation
                        (educationId,resumeId, candidateId,request)
        );
    }

    @DeleteMapping("/{educationId}")
    public ResponseEntity<APIResponse> deleteWorkExperience(
            @PathVariable Long educationId,
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId
    ){
        educationService.deleteEducation(educationId,resumeId,candidateId);
        return ResponseEntity.ok(
                new APIResponse("Work Education Deleted Successfully", true)
        );

    }

}
