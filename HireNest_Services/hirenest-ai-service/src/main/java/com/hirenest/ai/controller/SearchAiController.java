package com.hirenest.ai.controller;

import com.hirenest.ai.dto.request.JobAlertSuggestRequest;
import com.hirenest.ai.dto.request.SearchEnhanceRequest;
import com.hirenest.ai.dto.response.JobAlertSuggestResponse;
import com.hirenest.ai.dto.response.SearchEnhanceResponse;
import com.hirenest.ai.service.SearchAiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchAiController {

    private final SearchAiService searchAiService;

    @PostMapping("/enhance")
    public ResponseEntity<SearchEnhanceResponse> enhanceSearch(
            @Valid @RequestBody SearchEnhanceRequest request
    ) throws Exception {

        SearchEnhanceResponse response =
                searchAiService.enhanceSearch(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/job-alert-criteria")
    public ResponseEntity<JobAlertSuggestResponse> suggestJobAlertCriteria(
            @Valid @RequestBody JobAlertSuggestRequest request
    ) throws Exception {

        JobAlertSuggestResponse response =
                searchAiService.jobAlertCriteria(request);

        return ResponseEntity.ok(response);
    }
}
