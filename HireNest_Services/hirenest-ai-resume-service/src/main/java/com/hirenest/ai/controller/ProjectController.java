package com.hirenest.ai.controller;


import com.hirenest.ai.dto.request.ProjectRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.ProjectResponse;
import com.hirenest.ai.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/{resumeId}/project")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid ProjectRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projectService.createProject(resumeId,candidateId,request));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getProjectDetails(
            @PathVariable Long resumeId
    ){
        return ResponseEntity.ok(projectService.getProjectDetails(resumeId));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponse>updateProject(
            @PathVariable Long resumeId,
            @PathVariable Long projectId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid ProjectRequest request){
        return ResponseEntity.ok(
                projectService.updateEducation
                        (resumeId,projectId, candidateId,request)
        );
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<APIResponse> deleteProject(
            @PathVariable Long resumeId,
            @PathVariable Long projectId,
            @RequestHeader("User-X-Id") Long candidateId
    ){
        projectService.deleteProject(resumeId, projectId, candidateId);
        return ResponseEntity.ok(
                new APIResponse("Work Education Deleted Successfully", true)
        );

    }

}
