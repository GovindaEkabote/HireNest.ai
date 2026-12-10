package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.response.EducationResponse;
import com.hirenest.ai.model.Education;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class EducationMapper {

    private final ResumeService resumeService;

    public Education toEntity(Long resumeId, EducationRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Education.builder()
                .resume(resume)
                .institutionName(request.getInstitutionName())
                .degree(request.getDegree())
                .fieldOfStudy(request.getFieldOfStudy())
                .grade(request.getGrade())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentlyStudying(Boolean.TRUE.equals(request.getIsCurrentlyStudying()))
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }

    public EducationResponse toResponse(Education education){
        if (education == null){
            return  null;
        }

        return EducationResponse.builder()
                .id(education.getId())
                .institutionName(education.getInstitutionName())
                .degree(education.getDegree())
                .fieldOfStudy(education.getFieldOfStudy())
                .grade(education.getGrade())
                .startDate(education.getStartDate())
                .endDate(education.getEndDate())
                .isCurrentlyStudying(education.getIsCurrentlyStudying())
                .description(education.getDescription())
                .displayOrder(education.getDisplayOrder())
                .createdAt(education.getCreatedAt())
                .updatedAt(education.getUpdatedAt())
                .build();
    }

    public Education toUpdate(Education education, EducationRequest request){

        if (request.getInstitutionName() != null){
            education.setInstitutionName(request.getInstitutionName());
        }
        if (request.getDegree() != null){
            education.setDegree(request.getDegree());
        }
        if (request.getFieldOfStudy() != null){
            education.setFieldOfStudy(request.getFieldOfStudy());
        }
        if (request.getGrade() != null){
            education.setGrade(request.getGrade());
        }
        if (request.getStartDate() != null){
            education.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null){
            education.setEndDate(request.getEndDate());
        }
        if (request.getIsCurrentlyStudying() != null){
            education.setIsCurrentlyStudying(request.getIsCurrentlyStudying());
        }
        if (request.getDescription() != null){
            education.setDescription(request.getDescription());
        }
        if (request.getDisplayOrder() != null){
            education.setDisplayOrder(request.getDisplayOrder());
        }

        return education;
    }

}
