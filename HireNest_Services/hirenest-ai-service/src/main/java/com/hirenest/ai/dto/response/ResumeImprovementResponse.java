package com.hirenest.ai.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ResumeImprovementResponse {

    private int overallScore;
    private List<Improvement> improvement;
    private List<String> strengths;
    private String summary;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Improvement{
        private String section;
        private String issue;
        private String suggestion;
        private String priority;
    }

}
