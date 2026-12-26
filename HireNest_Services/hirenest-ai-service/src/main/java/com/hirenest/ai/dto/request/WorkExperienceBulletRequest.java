package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkExperienceBulletRequest {

    @NotBlank(message = "Job Title is required")
    private String jobTitle;

    private List<String> companyDetails;

    @NotBlank(message = "Raw Description is required")
    private String rewDescription;

    private String achievementsHint;
}
