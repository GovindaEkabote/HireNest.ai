package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.CreateResumeRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.PersonalInfoResponse;
import com.hirenest.ai.dto.response.ResumeResponse;
import com.hirenest.ai.service.ResumeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/create")
    public ResponseEntity<ResumeResponse> createResume(
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid CreateResumeRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(resumeService.createResume(candidateId,request));
    }

    @GetMapping("/{resumeId}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId
    ){
        return ResponseEntity.ok(resumeService.getMyResumeById(resumeId,candidateId));
    }

    @GetMapping("/my/{candidateId}")
    public ResponseEntity<List<ResumeResponse>> getMyResumes(
            @RequestHeader("X-User-Id") Long candidateId
    ){
        return ResponseEntity.ok(resumeService.getMyResumes(candidateId));
    }

    @PutMapping("/{resumeId}/personal-info")
    public ResponseEntity<ResumeResponse> updatePersonalInfo(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid PersonalInfoResponse response
            ){
        return ResponseEntity.ok(
                resumeService.updatePersonalInfo(resumeId, candidateId, response)
        );
    }

    @PatchMapping("/{resumeId}/summary")
    public ResponseEntity<ResumeResponse> updateSummary(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestParam String summary
    ){
        return ResponseEntity.ok(
                resumeService.updateSummary(resumeId, candidateId, summary)
        );
    }

    @PatchMapping("/{resumeId}/set-default")
    public ResponseEntity<ResumeResponse> setDefaultResume(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId
    ){
        return ResponseEntity.ok(
                resumeService.setDefaultResume(resumeId, candidateId)
        );
    }

    @DeleteMapping("/{resumeId}")
    public ResponseEntity<APIResponse> deleteResume(
            @PathVariable  Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId
    ){
        resumeService.deleteResume(resumeId, candidateId);
        return ResponseEntity.ok(
                new APIResponse("Resume Deleted Successfully", true)
        );
    }
}
