package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.ExperienceLevel;
import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.domain.JobType;
import com.hirenest.ai.domain.WorkMode;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.CompanySummaryResponse;
import com.hirenest.ai.dto.response.JobLocationResponse;
import com.hirenest.ai.dto.response.SalaryRangeResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobRequest {

    private String title;

    private String description;
    private String requirements;
    private String responsibilities;
    private String benefits;

    private Long employerId;
    private CompanyResponse companyResponse;

    private Long categoryId;

    private Set<Long> skillId;

    private Set<Long> tagIds;

    private JobLocationResponse jobLocation;

    private SalaryRangeResponse salaryRange;

    private JobType jobType;
    private WorkMode workMode;

    private ExperienceLevel experienceLevel;

    private Integer openings;
    private LocalDate applicationDeadLine;
    private LocalDate expires;

}
