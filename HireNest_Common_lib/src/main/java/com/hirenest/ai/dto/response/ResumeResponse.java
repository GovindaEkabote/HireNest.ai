package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.ResumeTemplate;
import com.hirenest.ai.domain.ResumeVisibility;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeResponse {

    private Long id;
    private Long candidateId;
    private String title;
    private ResumeTemplate template;
    private ResumeVisibility visibility;
    private Boolean isDefault;
    private PersonalInfoResponse personalInfo;
    private String summary;
    private Integer completionScore;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

//    private List<WorkExperienceResponse> workExperienceResponses;
//    private List<EducationResponse> educationResponses;
//    private List<ResumeSkillResponse> skillResponses;
//    private List<ProjectResponse> projectResponses;
//    private List<CertificationResponse> certificationResponses;
//    private List<AwardResponse> awardResponses;
//    private List<LanguageResponse> languageResponses;
}
