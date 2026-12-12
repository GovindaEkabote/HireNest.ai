package com.hirenest.ai.hirenest_ai_job_portal_service.controller;

import com.hirenest.ai.domain.ApplicationStatus;
import com.hirenest.ai.dto.request.ApplicationRequest;
import com.hirenest.ai.dto.request.CompanyApplicationFilterRequest;
import com.hirenest.ai.dto.request.UpdateApplicationStatusRequest;
import com.hirenest.ai.dto.request.WithdrawApplicationRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.ApplicationResponse;
import com.hirenest.ai.hirenest_ai_job_portal_service.service.ApplicationService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/application")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/create")
    public ResponseEntity<ApplicationResponse> createApplication(
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody ApplicationRequest request
            ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        applicationService.createApplication(
                                candidateId,request
                        )
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(
                applicationService.getApplicationById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getMyApplications(
            @RequestHeader("X-User-Id") Long candidateId
    ){
        return ResponseEntity.ok(
                applicationService.getMyApplications(candidateId)
        );
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationResponse>> getApplicationsForJob(
            @PathVariable Long jobId
    ){
        return ResponseEntity.ok(
                applicationService.getApplicationsForJob(jobId)
        );
    }

    @GetMapping("/company")
    public ResponseEntity<List<ApplicationResponse>> getApplicationsForCompany(
            @RequestHeader("X-User-Id") Long userId,
            @ModelAttribute CompanyApplicationFilterRequest request
            ){
        return ResponseEntity.ok(
                applicationService.getApplicationsForCompany(userId,request)
        );
    }

    @PatchMapping("/{applicationId}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(
            @PathVariable Long applicationId,
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody @Valid UpdateApplicationStatusRequest request
    ) throws Exception {
            return ResponseEntity.ok(
                    applicationService.updateStatus(applicationId, employerId, request.getStatus())
            );
    }

    @PatchMapping("/{applicationId}/withdraw")
    public ResponseEntity<ApplicationResponse> withdraw(
            @PathVariable Long applicationId,
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody @Valid WithdrawApplicationRequest request
    ) throws Exception {
        return ResponseEntity.ok(
                applicationService.withdraw(applicationId, employerId, request)
        );
    }

    @PatchMapping("/{applicationId}/toggleStar")
    public ResponseEntity<ApplicationResponse> toggleStar(
            @PathVariable Long applicationId,
            @RequestHeader("X-User-Id") Long employerId
    ) throws Exception {
        return ResponseEntity.ok(applicationService.toggleStar(applicationId, employerId));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteApplication(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long employerId
    ){
        return ResponseEntity.ok(new APIResponse("Application Deleted Successfully",true));
    }

}

