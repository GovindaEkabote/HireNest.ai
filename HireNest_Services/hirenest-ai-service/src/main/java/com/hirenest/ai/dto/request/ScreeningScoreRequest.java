package com.hirenest.ai.dto.request;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ScreeningScoreRequest {

    private String jobTitle;
    private String experienceLevel;
    private List<String> requiresSkills;
    private String responsibilities;
    private String candidateSummary;
    private List<String> candidateSkills;
    private List<String> candidateExperience;
}
