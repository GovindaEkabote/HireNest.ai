package com.hirenest.ai.service;

import com.hirenest.ai.client.GeminiClient;
import com.hirenest.ai.dto.request.JobDescriptionRequest;
import com.hirenest.ai.dto.response.AiTextResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobAiService {

    private final GeminiClient geminiClient;

    public AiTextResponse createJob(JobDescriptionRequest request){

        return null;
    }
}
