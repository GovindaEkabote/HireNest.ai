package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.JobType;
import com.hirenest.ai.dto.response.ResumeResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkExperienceRequest {


    @NotBlank(message = "Company name is required")
    private String companyName;
    private String companyLogoUrl;
    private String jobTitle;
    private JobType employmentType;
    private String location;
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrentJob=false;
    private String description;
    private List<String> technologies;
    private Integer displayOrder;

}
