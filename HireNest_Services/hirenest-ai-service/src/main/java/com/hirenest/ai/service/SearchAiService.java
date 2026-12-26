package com.hirenest.ai.service;

import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.JobAlertSuggestRequest;
import com.hirenest.ai.dto.request.SearchEnhanceRequest;
import com.hirenest.ai.dto.response.JobAlertSuggestResponse;
import com.hirenest.ai.dto.response.SearchEnhanceResponse;
import com.hirenest.ai.prompts.SearchAiServicePrompt;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchAiService {

    private final GeminiClient geminiClient;
    private final SearchAiServicePrompt searchAiServicePrompt;

    public SearchEnhanceResponse enhanceSearch(SearchEnhanceRequest request) throws Exception {

        String prompts = SearchAiServicePrompt.ENHANCE_SEARCH
                .formatted(
                        request.getQuery()
                );

        return geminiClient.generateJson(
                SearchAiServicePrompt.SYSTEM_PROMPT,
                prompts,
                SearchEnhanceResponse.class
        );
    }

    public JobAlertSuggestResponse jobAlertCriteria(JobAlertSuggestRequest request) throws Exception {
        String skills = request.getSkills() != null
                ? String.join(",", request.getSkills())
                : "Not Provided";
        String jobTitle = request.getPreviousJobTitle() != null
                ? String.join(",", request.getPreviousJobTitle())
                : "Not Provided";
        String education = request.getEducation() != null
                ? String.join(",", request.getEducation())
                : "Not Provided";

        String prompts = SearchAiServicePrompt.SUGGEST_JOB
                .formatted(
                        skills,
                        jobTitle,
                        education
                );

        return geminiClient.generateJson(
                SearchAiServicePrompt.SYSTEM_PROMPT,
                prompts,
                JobAlertSuggestResponse.class
        );
    }

}
