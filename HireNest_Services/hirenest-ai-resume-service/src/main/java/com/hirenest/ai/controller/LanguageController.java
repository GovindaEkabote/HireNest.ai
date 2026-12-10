
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.LanguageRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.LanguageResponse;
import com.hirenest.ai.service.LanguageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/{resumeId}/language")
public class LanguageController {

    private final LanguageService languageService;

    @PostMapping
    public ResponseEntity<LanguageResponse> addLanguage(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid LanguageRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(languageService.addLanguage(
                        resumeId, candidateId, request
                ));
    }

    @GetMapping
    public ResponseEntity<List<LanguageResponse>> getLanguages(
            @PathVariable Long resumeId
    ) {
        return ResponseEntity.ok(
                languageService.getLanguageDetails(resumeId)
        );
    }

    @PutMapping("/{languageId}")
    public ResponseEntity<LanguageResponse> updateLanguage(
            @PathVariable Long resumeId,
            @PathVariable Long languageId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid LanguageRequest request
    ) {
        return ResponseEntity.ok(
                languageService.updateLanguage(
                        languageId, resumeId, candidateId, request
                )
        );
    }

    @DeleteMapping("/{languageId}")
    public ResponseEntity<APIResponse> deleteLanguage(
            @PathVariable Long resumeId,
            @PathVariable Long languageId,
            @RequestHeader("User-X-Id") Long candidateId
    ) {
        languageService.deleteLanguage(
                languageId, resumeId, candidateId
        );

        return ResponseEntity.ok(
                new APIResponse("Language Deleted Successfully", true)
        );
    }
}
