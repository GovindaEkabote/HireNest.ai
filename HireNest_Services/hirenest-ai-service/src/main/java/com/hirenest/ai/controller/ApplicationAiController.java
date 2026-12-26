
package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.CoverLetterRequest;
import com.hirenest.ai.dto.request.ScreeningScoreRequest;
import com.hirenest.ai.dto.request.SkillsGapRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import com.hirenest.ai.dto.response.ScreeningScoreResponse;
import com.hirenest.ai.dto.response.SkillsGapResponse;
import com.hirenest.ai.service.ApplicationAiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai/application")
@RequiredArgsConstructor
public class ApplicationAiController {

    private final ApplicationAiService applicationAiService;

    @PostMapping("/cover-letter")
    public ResponseEntity<AiTextResponse> generateCoverLetter(
         @Valid @RequestBody CoverLetterRequest request
    ) throws Exception {

        AiTextResponse response =
                applicationAiService.generateCoverLetter(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/screening-score")
    public ResponseEntity<ScreeningScoreResponse> scoreCandidate(
            @RequestBody ScreeningScoreRequest request
    ) throws Exception {

        ScreeningScoreResponse response =
                applicationAiService.scoreCandidate(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/skills-gap")
    public ResponseEntity<SkillsGapResponse> analyzeSkillsGap(
            @RequestBody SkillsGapRequest request
    ) throws Exception {

        SkillsGapResponse response =
                applicationAiService.analyzeSkillsGap(request);

        return ResponseEntity.ok(response);
    }
}
