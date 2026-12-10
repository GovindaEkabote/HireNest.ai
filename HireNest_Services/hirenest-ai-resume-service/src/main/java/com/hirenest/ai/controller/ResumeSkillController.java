package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.ResumeSkillRequest;
import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.ResumeSkillResponse;
import com.hirenest.ai.service.ResumeSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/{resumeId}/resume-skill")
@RequiredArgsConstructor
public class ResumeSkillController {

    private final ResumeSkillService resumeSkillService;

    @PostMapping("/add")
    public ResponseEntity<ResumeSkillResponse> addSkill(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid ResumeSkillRequest request
    ){
        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(resumeSkillService.createResumeSkill(resumeId,candidateId,request));
    }

    @GetMapping
    public ResponseEntity<List<ResumeSkillResponse>> getResumeSkills(
            @PathVariable Long resumeId
    ){
       return  ResponseEntity.ok(resumeSkillService.getResumeSkills(resumeId));
    }

    @PutMapping("/{skillId}")
    public ResponseEntity<ResumeSkillResponse> updateSkill(
            @PathVariable Long skillId,
            @RequestHeader("User-X-Id") Long resumeId,
            @PathVariable Long candidateId,
            @RequestBody @Valid ResumeSkillRequest resumeSkillRequest){

        return ResponseEntity.ok(
                resumeSkillService.updateSkill(skillId,resumeId, candidateId, resumeSkillRequest)
        );

    }

    @DeleteMapping("/{skillId}")
    public ResponseEntity<APIResponse> deleteResumeSkill(
            @PathVariable Long skillId,
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId
    ){
        resumeSkillService.deleteSkill(skillId, resumeId,candidateId);
        return ResponseEntity.ok(
                new APIResponse("Work Experience Deleted Successfully", true)
        );
    }
}
