package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.AiStortListStatus;
import com.hirenest.ai.domain.ApplicationStatus;
import lombok.*;

@Getter
@Setter
@Builder
public class CompanyApplicationFilterRequest {

    private Long jobId;
    private ApplicationStatus status;
    private Boolean isStarred;
    private AiStortListStatus aiStortListStatus;
    private Integer minAiScore;
    private String sortBy;
}
