package com.hirenest.ai.controller;


import com.hirenest.ai.dto.request.JobDescriptionRequest;
import com.hirenest.ai.dto.request.SalaryRangeRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.SalaryRangeResponses;
import com.hirenest.ai.service.JobAiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai-job")
@RequiredArgsConstructor
public class AiJobController {

    private final JobAiService jobAiService;

    @PostMapping("/describe")
    public ResponseEntity<AiTextResponse> generateJobDescription(
            @Valid @RequestBody JobDescriptionRequest request
            ) throws Exception {
        AiTextResponse response = jobAiService.generateJobDescription(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/requirements")
    public ResponseEntity<AiTextResponse> generateJobRequirements(
            @RequestParam String title,
            @RequestParam(required = false) String category
    ) throws Exception {
        AiTextResponse response = jobAiService.generateJobRequirements(title, category);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/suggest")
    public ResponseEntity<SalaryRangeResponses> suggestSalaryRange(
            @Valid @RequestBody SalaryRangeRequest request
    ) throws Exception {
        SalaryRangeResponses response = jobAiService.suggestSalaryRange(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/generate-job")
    public ResponseEntity<AiTextResponse> generateJobResponsibilities(
            @RequestParam String title,
            @RequestParam(required = false) String category
    ) throws Exception {
        AiTextResponse response = jobAiService.generateJobResponsibilities(title, category);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/generate-benifits")
    public ResponseEntity<AiTextResponse> generateJobBenefits(
            @RequestParam String title,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String jobType
    ) throws Exception {
        AiTextResponse response = jobAiService.generateJobBenefits(title, category, jobType );
        return ResponseEntity.ok(response);
    }


    @PostMapping("/generate-skill")
    public ResponseEntity<AiTextResponse> generateSkillsForJobs(
            @RequestParam String title,
            @RequestParam(required = false) String description
    ) throws Exception {
        AiTextResponse response = jobAiService.generateSkillsForJobs(title, description);
        return ResponseEntity.ok(response);
    }

}
