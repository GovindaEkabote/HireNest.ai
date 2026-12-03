
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.UpdateUserRequest;
import com.hirenest.ai.dto.response.UserResponse;
import com.hirenest.ai.model.User;
import com.hirenest.ai.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        value = "/api/v1/user",
        produces = MediaType.APPLICATION_JSON_VALUE
)
@RequiredArgsConstructor
@Slf4j
@Tag(
        name = "User Profile",
        description = "Endpoints for User Service"
)
public class UserController {

    private final UserService userService;

    // 1. Get User By Email
    @GetMapping("/email")
    @Operation(
            summary = "Get user by Email",
            description = "Fetch a user using their unique Email"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<User> getUserByEmail(
            @RequestHeader("X-User-Email") String email
    ) {
        log.info("Fetching user by email: {}", email);

        return ResponseEntity.ok(
                userService.getUserByEmail(email)
        );
    }

    // 2. Get User By ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Get User by User ID",
            description = "Fetch a user using their ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<User> getUserById(
            @PathVariable Long id
    ) {
        log.info("Fetching user by ID: {}", id);

        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }

    // 3. Get All Users
    @GetMapping("/users")
    @Operation(
            summary = "Get all users",
            description = "ROLE_ADMIN and ROLE_EMPLOYEE can fetch all user details"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Users fetched successfully"),
            @ApiResponse(responseCode = "204", description = "No users found")
    })
    public ResponseEntity<List<User>> getAllUsers() {

        log.info("Fetching all users");

        List<User> users = userService.getAllUsers();

        if (users.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(users);
    }

    // 4. Update User Profile
    @PutMapping(
            value = "/profile",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(
            summary = "Update user profile",
            description = "Update the profile details of the authenticated user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Profile updated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "400", description = "Invalid request")
    })
    public ResponseEntity<UserResponse> updateProfile(
            @RequestHeader("X-User-Email") String email,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        log.info("Updating user profile for: {}", email);

        return ResponseEntity.ok(
                userService.updateProfile(email, request)
        );
    }

    // 5. Suspend User
    @PatchMapping("/{id}/suspend")
    @Operation(
            summary = "Suspend user",
            description = "Suspend a user account using user ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User suspended successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "409", description = "User already suspended")
    })
    public ResponseEntity<UserResponse> suspendUser(
            @PathVariable Long id
    ) throws Exception {

        log.info("Suspending user with ID: {}", id);

        return ResponseEntity.ok(
                userService.suspendUser(id)
        );
    }

    // 6. Activate User
    @PatchMapping("/{id}/activate")
    @Operation(
            summary = "Activate user",
            description = "Activate a previously suspended user account"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User activated successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "409", description = "User already active")
    })
    public ResponseEntity<UserResponse> activateUser(
            @PathVariable Long id
    ) throws Exception {

        log.info("Activating user with ID: {}", id);

        return ResponseEntity.ok(
                userService.activateUser(id)
        );
    }

    // 7. Delete User (Soft Delete)
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete user",
            description = "Soft delete a user account using user ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "409", description = "User already deleted")
    })
    public ResponseEntity<UserResponse> deleteUser(
            @PathVariable Long id
    ) throws Exception {

        log.info("Deleting user with ID: {}", id);

        return ResponseEntity.ok(
                userService.deleteUser(id)
        );
    }
}
