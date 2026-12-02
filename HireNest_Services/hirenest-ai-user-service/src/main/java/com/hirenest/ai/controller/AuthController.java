package com.hirenest.ai.controller;


import com.hirenest.ai.dto.request.LoginRequest;
import com.hirenest.ai.dto.request.RefreshRequest;
import com.hirenest.ai.dto.request.SignupRequest;
import com.hirenest.ai.dto.request.UserResponse;
import com.hirenest.ai.dto.response.AuthResponse;
import com.hirenest.ai.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(
        value = "/api/v1/auth",
        produces =  MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Tag(
        name = "Authentication",
        description = "Endpoints for user authentication and authorization"
)
public class AuthController {

    private final AuthService authService;


    @PostMapping(
            value = "/signup",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Create Flight Cabin Ancillary")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Related resource not found"),
            @ApiResponse(responseCode = "409", description = "Resource already exists")
    })
    public ResponseEntity<AuthResponse> signup(
            @Valid @RequestBody SignupRequest authRequest
    ) {
        AuthResponse response = authService.signup(authRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @PostMapping("/login")
    @Operation(
            summary = "login",
            description = "Authenticate user and generate JWT"
    )
    @ApiResponse(
            responseCode = "200",
            description = "User logged in successfully"
    )
    public ResponseEntity<AuthResponse> login(
            @RequestBody @Valid LoginRequest request
    ) throws Exception{
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(authResponse);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(
            @RequestBody RefreshRequest request) {

        return ResponseEntity.ok(
                authService.refreshToken(request)
        );
    }
}
