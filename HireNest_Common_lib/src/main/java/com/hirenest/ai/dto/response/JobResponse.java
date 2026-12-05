package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.ExperienceLevel;
import com.hirenest.ai.domain.JobStatus;
import com.hirenest.ai.domain.JobType;
import com.hirenest.ai.domain.WorkMode;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponse {

    private Long id;
    private String title;

    private String description;
    private String requirements;
    private String responsibilities;
    private String benefits;
    private Long employerId;
    private CompanyResponse company;

//    private JobCategory category;
//
//    private Set<JobSkill> skills;
//
//    private Set<JobTab> tabs;

    private JobLocationResponse  jobLocation;

    private SalaryRangeResponse salaryRange;

    private JobType jobType;
    private WorkMode workMode;

    private ExperienceLevel experienceLevel;
    private JobStatus status;
    private Integer openings;
    private LocalDate applicationDeadLine;
    private LocalDate expires;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime publishedAt;
    private LocalDateTime closedAt;
}
