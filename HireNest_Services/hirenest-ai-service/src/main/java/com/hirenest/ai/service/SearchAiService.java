package com.hirenest.ai.service;

import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.SearchEnhanceRequest;
import com.hirenest.ai.dto.response.SearchEnhanceResponse;
import com.hirenest.ai.prompts.SearchAiServicePrompt;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchAiService {

    private final GeminiClient geminiClient;
    private final SearchAiServicePrompt searchAiServicePrompt;

    public SearchEnhanceResponse enhanceSearch(SearchEnhanceRequest request){



        return null;
    }


}
