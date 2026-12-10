
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.AwardRequest;
import com.hirenest.ai.dto.response.APIResponse;
import com.hirenest.ai.dto.response.AwardResponse;
import com.hirenest.ai.service.AwardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/{resumeId}/awards")
public class AwardController {

    private final AwardService awardService;

    @PostMapping
    public ResponseEntity<AwardResponse> createAward(
            @PathVariable Long resumeId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid AwardRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(awardService.createAward(
                        resumeId, candidateId, request
                ));
    }

    @GetMapping
    public ResponseEntity<List<AwardResponse>> getAwards(
            @PathVariable Long resumeId
    ) {
        return ResponseEntity.ok(
                awardService.getAwardDetails(resumeId)
        );
    }

    @PutMapping("/{awardId}")
    public ResponseEntity<AwardResponse> updateAward(
            @PathVariable Long resumeId,
            @PathVariable Long awardId,
            @RequestHeader("User-X-Id") Long candidateId,
            @RequestBody @Valid AwardRequest request
    ) {
        return ResponseEntity.ok(
                awardService.updateAward(
                        awardId, resumeId, candidateId, request
                )
        );
    }

    @DeleteMapping("/{awardId}")
    public ResponseEntity<APIResponse> deleteAward(
            @PathVariable Long resumeId,
            @PathVariable Long awardId,
            @RequestHeader("User-X-Id") Long candidateId
    ) {
        awardService.deleteAward(awardId, resumeId, candidateId);

        return ResponseEntity.ok(
                new APIResponse("Award Deleted Successfully", true)
        );
    }
}
