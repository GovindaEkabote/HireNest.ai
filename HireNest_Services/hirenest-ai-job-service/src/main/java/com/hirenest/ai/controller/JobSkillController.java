package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.JobSkillRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.JobSkillResponse;
import com.hirenest.ai.model.JobSkill;
import com.hirenest.ai.service.JobSkillService;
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
import java.util.Set;

@RestController
@RequestMapping("/api/v1/jobs/skill")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Job Skill Management", description = "APIs for creating, updating, deleting, retrieving, and managing job skills.")
public class JobSkillController {

    private final JobSkillService jobSkillService;

    @PostMapping("/create")
    @Operation(summary = "Create Job Skill", description = "Creates a new job skill.")
    public ResponseEntity<JobSkillResponse> createSkill(@RequestBody @Valid JobSkillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobSkillService.createSkill(request));
    }

    @GetMapping("/all")
    @Operation(summary = "Get All Job Skills", description = "Retrieves all available job skills.")
    public ResponseEntity<List<JobSkillResponse>> getAllSkills() {
        return ResponseEntity.ok(jobSkillService.getAllSkills());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Job Skill By ID", description = "Retrieves a job skill using its ID.")
    public ResponseEntity<JobSkillResponse> getSkillsById(@Parameter(description = "Job skill ID", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(jobSkillService.getSkillsById(id));
    }

    @PutMapping("/update/skill/{id}")
    @Operation(summary = "Update Job Skill", description = "Updates an existing job skill using its ID.")
    public ResponseEntity<JobSkillResponse> updateSkill(@Parameter(description = "Job skill ID", example = "1") @PathVariable Long id, @RequestBody @Valid JobSkillRequest request) {
        return ResponseEntity.ok(jobSkillService.updateSkill(id, request));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete Job Skill", description = "Deletes a job skill using its ID.")
    public ResponseEntity<APIResponse> deleteSkill(@Parameter(description = "Job skill ID", example = "1") @PathVariable Long id) {
        jobSkillService.deleteSkill(id);
        return ResponseEntity.ok(new APIResponse("Delete Skill successfully", true));
    }

    @GetMapping("/skills/{ids}")
    @Operation(summary = "Get Job Skills By IDs", description = "Retrieves multiple job skills using a set of skill IDs.")
    public ResponseEntity<Set<JobSkill>> getSkillsByIds(@Parameter(description = "Comma-separated job skill IDs", example = "1,2,3") @PathVariable Set<Long> ids) {
        return ResponseEntity.ok(jobSkillService.getSkillsByIds(ids));
    }
}