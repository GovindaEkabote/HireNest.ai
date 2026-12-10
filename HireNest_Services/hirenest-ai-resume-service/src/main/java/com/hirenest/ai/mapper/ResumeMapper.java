package com.hirenest.ai.mapper;

import com.hirenest.ai.domain.ResumeTemplate;
import com.hirenest.ai.domain.ResumeVisibility;
import com.hirenest.ai.dto.request.CreateResumeRequest;
import com.hirenest.ai.dto.response.*;
import com.hirenest.ai.model.PersonalInfo;
import com.hirenest.ai.model.Resume;

import java.time.LocalDateTime;
import java.util.List;

public class ResumeMapper {

    public static Resume toEntity(Long candidateId, CreateResumeRequest request){

        if (request==null){
            return null;
        }

        return Resume.builder()
                .candidateId(candidateId)
                .title(request.getTitle())
                .template(request.getTemplate())
                .visibility(request.getVisibility())
                .active(true)
                .isDefault(Boolean.TRUE.equals(request.getIsDefault()))
                .build();
    }

    public static ResumeResponse toResponse(
            Resume resume,
            List<WorkExperienceResponse> workExperienceResponses,
            List<EducationResponse> educationResponses,
            List<ResumeSkillResponse> skillResponses,
            List<ProjectResponse> projectResponses,
            List<LanguageResponse> languageResponses,
            List<AwardResponse> awardResponses,
            List<CertificateResponse>certificateResponses
    ){

        if (resume == null){
            return null;
        }

        return ResumeResponse.builder()
                .id(resume.getId())
                .candidateId(resume.getCandidateId())
                .title(resume.getTitle())
                .template(resume.getTemplate())
                .visibility(resume.getVisibility())
                .isDefault(resume.getIsDefault())
                .personalInfo(ResumeMapper.toPersonalResponse(resume.getPersonalInfo()))
                .summary(resume.getSummary())
                .workExperienceResponses(workExperienceResponses)
                .educationResponses(educationResponses)
                .skillResponses(skillResponses)
                .projectResponses(projectResponses)
                .languageResponses(languageResponses)
                .awardResponses(awardResponses)
                .certificationResponses(certificateResponses)
                .completionScore(resume.getCompletionScore())
                .createdAt(resume.getCreatedAt())
                .updatedAt(resume.getUpdatedAt())
                .build();
    }

    public static PersonalInfoResponse toPersonalResponse(PersonalInfo personalInfo){
        if (personalInfo == null){
            return null;
        }

        return PersonalInfoResponse.builder()
                .firstName(personalInfo.getFirstName())
                .lastName(personalInfo.getLastName())
                .headline(personalInfo.getHeadline())
                .email(personalInfo.getEmail())
                .phone(personalInfo.getPhone())
                .city(personalInfo.getCity())
                .country(personalInfo.getCountry())
                .linkedinUrl(personalInfo.getLinkedinUrl())
                .gitHubUrl(personalInfo.getGitHubUrl())
                .portfolioUrl(personalInfo.getPortfolioUrl())
                .websiteUrl(personalInfo.getWebsiteUrl())
                .build();
    }

}
