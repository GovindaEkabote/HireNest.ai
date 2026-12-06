
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.JobRequest;
import com.hirenest.ai.dto.request.JobSearchRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.JobResponse;
import com.hirenest.ai.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jobs")
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Job Management",
        description = """
                APIs for managing job postings.
                Employers can create, update, publish, close,
                and delete jobs. Users can search and retrieve
                available job postings.
                """
)
public class JobController {

    private final JobService jobService;

    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(
            summary = "Create a new job",
            description = """
                    Creates a new job posting for the authenticated employer.
                    The employer ID is obtained from the X-User-Id request header.

                    The job is created using the provided job details.
                    Returns the newly created job information.
                    """,
            operationId = "createJob",
            tags = {"Job Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Job created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data or validation failure",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Employer is not authorized to create a job",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Related company or employer not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Job already exists or conflicts with existing data",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<JobResponse> createJob(
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody JobRequest request
    ) {
        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(
                jobService.createJob(employerId, request)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get job by ID",
            description = """
                    Retrieves the details of a specific job using its ID.
                    Returns the corresponding job information.
                    """,
            operationId = "getJobById"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Job retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Job not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<JobResponse> getJobById(
            @PathVariable Long id
    ) throws Exception {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @GetMapping
    @Operation(
            summary = "Search and retrieve jobs",
            description = """
                    Retrieves job postings based on the search criteria.
                    Supports filtering through JobSearchRequest parameters.

                    Returns a list of matching jobs.
                    """,
            operationId = "getJobs"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Jobs retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid search parameters",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<List<JobResponse>> getJobs(
            @ModelAttribute JobSearchRequest request
    ) {
        return ResponseEntity.ok(jobService.getJobs(request));
    }

    @GetMapping("/company/{companyId}")
    @Operation(
            summary = "Get jobs by company",
            description = """
                    Retrieves all job postings associated with
                    the specified company ID.

                    Returns a list of jobs belonging to that company.
                    """,
            operationId = "getJobsByCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company jobs retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<List<JobResponse>> getJobsByCompany(
            @PathVariable Long companyId
    ) {
        return ResponseEntity.ok(jobService.getJobByCompany(companyId));
    }

    @GetMapping("/admin")
    @Operation(
            summary = "Get all jobs for admin",
            description = """
                    Retrieves all job postings available in the system.
                    Intended for administrative purposes.

                    Returns a list of all jobs regardless of their status.
                    """,
            operationId = "getAllJobsAdmin"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "All jobs retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Admin access required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<List<JobResponse>> getAllJobsAdmin() {
        return ResponseEntity.ok(jobService.getAllJobsAdmin());
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing job",
            description = """
                    Updates an existing job posting using its ID.
                    The employer ID is obtained from the X-User-Id header.

                    Only the authorized employer can update the job.
                    Returns the updated job information.
                    """,
            operationId = "updateJob"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Job updated successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid job update data",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Employer is not authorized to update this job",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Job not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody @Valid JobRequest request
    ) throws Exception {
        return ResponseEntity.ok(
                jobService.updateJob(id, employerId, request)
        );
    }

    @PatchMapping("/{id}/publish")
    @Operation(
            summary = "Publish a job",
            description = """
                    Publishes an existing job posting.
                    The employer ID is obtained from the X-User-Id header.

                    Only the authorized employer can publish the job.
                    Returns the updated job information.
                    """,
            operationId = "publishJob"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Job published successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Employer is not authorized to publish this job",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Job not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Job cannot be published in its current state",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<JobResponse> publishJob(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long employerId
    ) throws Exception {
        return ResponseEntity.ok(
                jobService.publishJob(id, employerId)
        );
    }

    @PatchMapping("/{id}/close")
    @Operation(
            summary = "Close a job",
            description = """
                    Closes an existing job posting.
                    The employer ID is obtained from the X-User-Id header.

                    Only the authorized employer can close the job.
                    Returns the updated job information.
                    """,
            operationId = "closeJob"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Job closed successfully",
                    content = @Content(
                            schema = @Schema(implementation = JobResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Employer is not authorized to close this job",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Job not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Job cannot be closed in its current state",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<JobResponse> closeJob(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long employerId
    ) throws Exception {
        return ResponseEntity.ok(
                jobService.closeJob(id, employerId)
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a job",
            description = """
                    Deletes an existing job posting using its ID.
                    The employer ID is obtained from the X-User-Id header.

                    Only the authorized employer should be allowed
                    to delete the job.
                    """,
            operationId = "deleteJob"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Job deleted successfully",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Employer is not authorized to delete this job",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Job not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<APIResponse> deleteJob(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long employerId
    ) throws Exception {
                jobService.deleteJob(id,employerId);
        return ResponseEntity.ok(
                new APIResponse("Job Deleted Successfully", true)
        );
    }
}
