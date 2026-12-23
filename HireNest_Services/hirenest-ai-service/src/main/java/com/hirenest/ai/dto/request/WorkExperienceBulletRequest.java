package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class WorkExperienceBulletRequest {

    @NotBlank(message = "Job Title is required")
    private String jobTitle;

    private List<String> companyDetails;

    @NotBlank(message = "Raw Description is required")
    private String rewDescription;

    private String achievementsHint;
}
