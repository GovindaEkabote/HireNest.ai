package com.hirenest.ai.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import com.hirenest.ai.config.GeminiProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@RequiredArgsConstructor
@Component
public class GeminiClient {

    private final GeminiProperties geminiProperties;
    private final Client client;
    private final ObjectMapper objectMapper;

    public String generateText(String systemInstruction,String prompt) throws Exception {
        return generateText(
                systemInstruction,
                prompt,
                geminiProperties.getTemperature(),
                geminiProperties.getMaxOutputTokens()
        );
    }


    public String generateText(String systemInstruction, String prompt, double temp, int maxToken) throws Exception {
        return callText(
                systemInstruction,
                prompt,
                (float) geminiProperties.getTemperature(),
                geminiProperties.getMaxOutputTokens()
        );
    }

    public <T> T generateJson(String systemInstruction, String prompt, Class<T> responseType) throws Exception {
        return callJson(
                systemInstruction,
                prompt,
                responseType
        );
    }

    private String callText(String systemInstruction, String prompt, float temp, int maxToken ){
            try {
                GenerateContentConfig config = buildConfig(
                        systemInstruction,
                        temp,
                        maxToken,
                        false
                );
                GenerateContentResponse response = client.models.generateContent(
                        geminiProperties.getModel(),
                        prompt,
                        config
                );
                String text = response.text();
                return text;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
    }

    private <T> T callJson(String systemInstruction, String prompt, Class<T> responseType){
        try {
            GenerateContentConfig config = buildConfig(
                    systemInstruction,
                    0.3f,
                    geminiProperties.getMaxOutputTokens(),
                    true
            );
            GenerateContentResponse response = client.models.generateContent(
                    geminiProperties.getModel(),
                    prompt,
                    config
            );
            return objectMapper.readValue(response.text(), responseType);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private GenerateContentConfig buildConfig(
            String systemInstruction,
            float temp,
            int maxToken,
            boolean jsonMode
    ) {
        GenerateContentConfig.Builder builder=GenerateContentConfig.builder()
                .temperature(temp)
                .maxOutputTokens(maxToken);

        if (systemInstruction != null && !systemInstruction.isBlank()){
            builder.systemInstruction(
                    Content.fromParts(
                            Part.fromText(systemInstruction)
                    )
            );
        }
        if (jsonMode){
            builder.responseMimeType("application/json");
        }
        return builder.build();
    }

}
