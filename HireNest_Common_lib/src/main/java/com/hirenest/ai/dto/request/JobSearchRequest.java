package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.ExperienceLevel;
import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.domain.JobType;
import com.hirenest.ai.domain.WorkMode;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobSearchRequest {

    private String keyword;
    private Long categoryId;
    private List<Long> skillIds;
    private List<Long> tagId;
    private Long companyId;
    private String location;
    private BigDecimal minSalary;
    private BigDecimal maxSalary;
    private JobType jobType;
    private WorkMode workMode;
    private ExperienceLevel experienceLevel;
    private JobStatus jobStatus;
    private Integer minOpenings;
    private Integer maxOpenings;

}
