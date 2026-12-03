
package com.hirenest.ai.controller;

import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import com.hirenest.ai.dto.request.CompanyRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.service.CompanyService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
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
@RequestMapping(
        value = "/api/v1/company",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "Company Management",
        description = """
                APIs for managing company profiles, retrieving company
                information, updating company details, and managing
                company verification status.
                """
)
public class CompanyController {

    private final CompanyService companyService;


    // CREATE COMPANY
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(
            summary = "Register a new company",
            description = """
                    Creates a new company profile for the authenticated
                    user. The owner ID is obtained from the X-User-Id
                    request header.

                    A successful request returns the newly created
                    company profile.
                    """,
            operationId = "createCompany",
            tags = {"Company Management"}
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Company created successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data or validation failure",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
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
                    description = "User is not authorized to create a company",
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
                    description = "Company already exists",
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
    public ResponseEntity<CompanyResponse> createCompany(

            @Parameter(
                    description = "Unique identifier of the company owner",
                    required = true,
                    example = "101",
                    in = ParameterIn.HEADER
            )
            @RequestHeader("X-User-Id") Long ownerId,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Company registration details",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CompanyRequest.class)
                    )
            )
            @Valid @RequestBody CompanyRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(companyService.createCompany(ownerId, request));
    }
    // GET COMPANY BY ID
    @GetMapping("/{companyId}")
    @Operation(
            summary = "Get company by ID",
            description = """
                    Retrieves the details of a company using its unique
                    company identifier.
                    """,
            operationId = "getCompanyById"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid company ID",
                    content = @Content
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
    public ResponseEntity<CompanyResponse> getCompanyById(

            @Parameter(
                    description = "Unique company identifier",
                    required = true,
                    example = "1001"
            )
            @PathVariable Long companyId
    ) {
        return ResponseEntity.ok(
                companyService.getCompanyById(companyId)
        );
    }
    // GET COMPANY BY SLUG
    @GetMapping("/slug/{slug}")
    @Operation(
            summary = "Get company by slug",
            description = """
                    Retrieves a company profile using its unique,
                    human-readable URL slug.

                    Example: /api/v1/company/slug/google-india
                    """,
            operationId = "getCompanyBySlug"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company with the specified slug not found",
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
    public ResponseEntity<CompanyResponse> getCompanyBySlug(

            @Parameter(
                    description = "Unique URL-friendly company slug",
                    required = true,
                    example = "google-india"
            )
            @PathVariable String slug
    ) {
        return ResponseEntity.ok(
                companyService.getCompanyBySlug(slug)
        );
    }

    // GET MY COMPANY
    @GetMapping("/my")
    @Operation(
            summary = "Get my company profile",
            description = """
                    Retrieves the company profile associated with
                    the specified authenticated user.

                    The owner ID is supplied through the X-User-Id header.
                    """,
            operationId = "getMyCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company profile retrieved successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No company profile found for this user",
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
    public ResponseEntity<CompanyResponse> getMyCompany(

            @Parameter(
                    description = "Unique identifier of the company owner",
                    required = true,
                    example = "101",
                    in = ParameterIn.HEADER
            )
            @RequestHeader("X-User-Id") Long ownerId
    ) {
        return ResponseEntity.ok(
                companyService.getMyCompany(ownerId)
        );
    }

    // GET ALL COMPANIES
    @GetMapping
    @Operation(
            summary = "Get all companies",
            description = """
                    Retrieves company profiles with optional filters.

                    All filters are optional. When multiple filters
                    are provided, they are applied together.

                    Results may include all matching company records.
                    """,
            operationId = "getAllCompanies"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Companies retrieved successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(
                                    implementation = CompanyResponse.class,
                                    type = "array"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid filter parameter",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<List<CompanyResponse>> getAllCompanies(

            @Parameter(
                    description = "Filter companies by company type",
                    example = "STARTUP"
            )
            @RequestParam(required = false)
            CompanyType companyType,

            @Parameter(
                    description = "Filter companies by industry",
                    example = "INFORMATION_TECHNOLOGY"
            )
            @RequestParam(required = false)
            IndustryType industryType,

            @Parameter(
                    description = "Filter companies by verification or operational status",
                    example = "VERIFIED"
            )
            @RequestParam(required = false)
            CompanyStatus companyStatus
    ) {
        return ResponseEntity.ok(
                companyService.getAllCompanies(
                        companyType,
                        industryType,
                        companyStatus
                )
        );
    }

    // UPDATE COMPANY
    @PutMapping(
            value = "/{companyId}",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(
            summary = "Update company profile",
            description = """
                    Updates the company profile identified by the
                    provided company ID.

                    Only the company owner is permitted to update
                    the associated company profile.

                    PUT represents a complete resource update;
                    ensure the request contains all required fields.
                    """,
            operationId = "updateCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company updated successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User is not authorized to update this company",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company not found",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<CompanyResponse> updateCompany(

            @RequestHeader("X-User-Id") Long ownerId,
            @Valid @RequestBody CompanyRequest request,
            @PathVariable Long companyId
    ) {
        return ResponseEntity.ok(
                companyService.updateCompany(ownerId, request, companyId)
        );
    }

    // VERIFY COMPANY
    @PatchMapping("/{id}/verify")
    @Operation(
            summary = "Verify company profile",
            description = """
                    Changes the verification status of the specified
                    company to verified.

                    This operation should be restricted to authorized
                    administrators or verification authorities.
                    """,
            operationId = "verifyCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company verified successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Insufficient permissions to verify company",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company not found",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<CompanyResponse> verifyCompany(

            @Parameter(
                    description = "Unique identifier of the company to verify",
                    required = true,
                    example = "1001"
            )
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                companyService.verifyCompany(id)
        );
    }

    // DEACTIVATE COMPANY
    @PatchMapping("/{id}/deactivate")
    @Operation(
            summary = "Deactivate company profile",
            description = """
                    Deactivates the specified company profile.

                    The company record remains in the system,
                    but its status is changed to inactive.
                    """,
            operationId = "deactivateCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company deactivated successfully",
                    content = @Content(
                            schema = @Schema(implementation = CompanyResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Insufficient permissions to deactivate company",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company not found",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<CompanyResponse> deactivateCompany(

            @Parameter(
                    description = "Unique identifier of the company to deactivate",
                    required = true,
                    example = "1001"
            )
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                companyService.deactivatedCompany(id)
        );
    }

    // DELETE COMPANY
    @DeleteMapping("/{companyId}")
    @Operation(
            summary = "Delete company profile",
            description = """
                    Permanently deletes the specified company profile.

                    Only the company owner is permitted to perform
                    this operation.

                    This action may be irreversible.
                    """,
            operationId = "deleteCompany"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Company deleted successfully",
                    content = @Content(
                            schema = @Schema(implementation = APIResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid company identifier",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "User is not authorized to delete this company",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Company not found",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content
            )
    })
    public ResponseEntity<APIResponse> deleteCompany(

            @Parameter(
                    description = "Unique identifier of the company",
                    required = true,
                    example = "1001"
            )
            @PathVariable Long companyId,

            @Parameter(
                    description = "Unique identifier of the company owner",
                    required = true,
                    example = "101",
                    in = ParameterIn.HEADER
            )
            @RequestHeader("X-User-Id") Long ownerId
    ) throws Exception {

        companyService.deleteCompany(companyId, ownerId);

        return ResponseEntity.ok(
                new APIResponse("Company deleted successfully", true)
        );
    }
}
