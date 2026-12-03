
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.EmailChangeRequest;
import com.hirenest.ai.dto.request.VerifyEmailOtpRequest;
import com.hirenest.ai.service.EmailVerificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/email")
@RequiredArgsConstructor
public class EmailVerificationController {

    private final EmailVerificationService emailVerificationService;

    @PostMapping("/request-otp")
    public ResponseEntity<String> requestOtp(
            @Valid @RequestBody EmailChangeRequest request) throws BadRequestException {

        emailVerificationService.sendEmailChangeOtp(
                request.getCurrentEmail(),
                request
        );

        return ResponseEntity.ok("OTP sent successfully");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @Valid @RequestBody VerifyEmailOtpRequest request) throws BadRequestException {

        emailVerificationService.varifyEmailChangeOtp(
                request.getCurrentEmail(),
                request
        );

        return ResponseEntity.ok("Email updated successfully");
    }
}
