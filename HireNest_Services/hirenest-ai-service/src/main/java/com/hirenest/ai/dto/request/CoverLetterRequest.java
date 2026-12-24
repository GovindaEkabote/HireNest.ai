package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CoverLetterRequest {

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    private String jobDescription;

    @NotBlank(message = "Candidate title is required")
    private String candidateName;

    private String candidateSummary;

    private List<String> candidateSkills;

    private List<String> candidateExperience;

    private String targetCompanyName;


}
