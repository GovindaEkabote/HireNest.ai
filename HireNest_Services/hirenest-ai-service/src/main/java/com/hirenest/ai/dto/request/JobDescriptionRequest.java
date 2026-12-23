package com.hirenest.ai.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class JobDescriptionRequest {

    @NotBlank(message = "Job title is required")
    private String title;
    private List<String> skills;
    private String experiencedLevel;
    private String jobType;
    private String workMode;
    private String category;
    private String additionalContext;
}
