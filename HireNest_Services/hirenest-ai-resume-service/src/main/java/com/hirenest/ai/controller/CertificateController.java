
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.CertificateRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.CertificateResponse;
import com.hirenest.ai.service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/{resumeId}/certificates")
public class CertificateController {

    private final CertificateService certificateService;

    @PostMapping
    public ResponseEntity<CertificateResponse> createCertificate(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid CertificateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(certificateService.createCertificate(
                        resumeId, candidateId, request
                ));
    }

    @GetMapping
    public ResponseEntity<List<CertificateResponse>> getCertificates(
            @PathVariable Long resumeId
    ) {
        return ResponseEntity.ok(
                certificateService.getCertificateDetails(resumeId)
        );
    }

    @PutMapping("/{certificateId}")
    public ResponseEntity<CertificateResponse> updateCertificate(
            @PathVariable Long resumeId,
            @PathVariable Long certificateId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid CertificateRequest request
    ) {
        return ResponseEntity.ok(
                certificateService.updateCertificate(
                        certificateId, resumeId, candidateId, request
                )
        );
    }

    @DeleteMapping("/{certificateId}")
    public ResponseEntity<APIResponse> deleteCertificate(
            @PathVariable Long resumeId,
            @PathVariable Long certificateId,
            @RequestHeader("User-X-Id") Long candidateId
    ) {
        certificateService.deleteCertificate(
                certificateId, resumeId, candidateId
        );

        return ResponseEntity.ok(
                new APIResponse("Certificate Deleted Successfully", true)
        );
    }
}
