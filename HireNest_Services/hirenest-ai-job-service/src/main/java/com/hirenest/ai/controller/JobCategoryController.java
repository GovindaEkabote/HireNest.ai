
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.JobCategoryRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.JobCategoryResponse;
import com.hirenest.ai.dto.response.JobResponse;
import com.hirenest.ai.service.JobCategoryService;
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
@RequestMapping("/api/v1/jobs/category")
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Job Category Management",
        description = """
                APIs for managing job categories.
                Employers can create, update, and delete job categories.
                Users can retrieve all available job categories
                or search for a category by its ID.
                """
)
public class JobCategoryController {

    private final JobCategoryService jobCategoryService;

    @PostMapping("/create")
    @Operation(
            summary = "Create a new job category",
            description = """
                    Creates a new job category using the provided details.
                    Returns the newly created job category information.
                    """,
            operationId = "createCategory",
            tags = {"Job Category Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Job category created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = JobCategoryResponse.class)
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
                    description = "User is not authorized",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Related resource not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Category already exists or conflicts with existing data",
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
    public ResponseEntity<JobCategoryResponse> createCategory(
            @RequestBody @Valid JobCategoryRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobCategoryService.createCategory(request));
    }

    @GetMapping("/all")
    @Operation(
            summary = "Get all job categories",
            description = "Retrieves a list of all available job categories.",
            operationId = "getAllCategories",
            tags = {"Job Category Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Categories retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = JobCategoryResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<List<JobCategoryResponse>> getAllCategories() {
        return ResponseEntity.ok(jobCategoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get job category by ID",
            description = "Retrieves a specific job category using its unique ID.",
            operationId = "getCategoryById",
            tags = {"Job Category Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Category retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = JobCategoryResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Category not found",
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
    public ResponseEntity<JobCategoryResponse> getCategoryById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(jobCategoryService.getCategoryById(id));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update job category",
            description = """
                    Updates an existing job category using its ID
                    and the provided category details.
                    Returns the updated job category information.
                    """,
            operationId = "updateCategory",
            tags = {"Job Category Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Category updated successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = JobCategoryResponse.class)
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
                    responseCode = "404",
                    description = "Category not found",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Category update conflict",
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
    public ResponseEntity<JobCategoryResponse> updateCategory(
            @PathVariable Long id,
            @RequestBody @Valid JobCategoryRequest request
    ) throws Exception {
        return ResponseEntity.ok(jobCategoryService.updateCategory(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete job category",
            description = "Deletes an existing job category using its unique ID.",
            operationId = "deleteCategory",
            tags = {"Job Category Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Category deleted successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Category not found",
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
    public ResponseEntity<APIResponse> deleteCategory(
            @PathVariable Long id
    ) throws Exception {
        jobCategoryService.deleteCategory(id);
        return ResponseEntity.ok(
                new APIResponse("Category deleted successfully", true)
        );
    }
}
