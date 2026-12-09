package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.WorkExperienceResponse;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.model.WorkExperience;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@RequiredArgsConstructor
@Configuration
public class WorkExperienceMapper {

    private final ResumeService resumeService;

    public  WorkExperience toEntity(Long resumeId,  WorkExperienceRequest request){

        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request==null){
            return null;
        }

        return WorkExperience.builder()
                .resume(resume)
                .companyName(request.getCompanyName())
                .companyLogoUrl(request.getCompanyLogoUrl())
                .jobTitle(request.getJobTitle())
                .employmentType(request.getEmploymentType())
                .location(request.getLocation())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrentJob(true)
                .technologies(request.getTechnologies() != null ? request.getTechnologies() : List.of())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }

    public WorkExperienceResponse toResponse(WorkExperience workExperience){
        if (workExperience == null){
            return null;
        }
        return WorkExperienceResponse.builder()
                .id(workExperience.getId())
                .companyName(workExperience.getCompanyName())
                .companyLogoUrl(workExperience.getCompanyLogoUrl())
                .jobTitle(workExperience.getJobTitle())
                .employmentType(workExperience.getEmploymentType())
                .location(workExperience.getLocation())
                .startDate(workExperience.getStartDate())
                .endDate(workExperience.getEndDate())
                .isCurrentJob(workExperience.getIsCurrentJob())
                .description(workExperience.getDescription())
                .technologies(workExperience.getTechnologies())
                .displayOrder(workExperience.getDisplayOrder())
                .build();
    }

    public WorkExperience toUpdate(WorkExperience workExperience ,WorkExperienceRequest request){

        if (request.getCompanyName() != null){
            workExperience.setCompanyName(request.getCompanyName());
        }
        if (request.getCompanyLogoUrl() != null){
            workExperience.setCompanyLogoUrl(request.getCompanyLogoUrl());
        }
        if (request.getJobTitle() != null){
            workExperience.setJobTitle(request.getJobTitle());
        }
        if (request.getEmploymentType() != null){
            workExperience.setEmploymentType(request.getEmploymentType());
        }

        if (request.getLocation() != null){
            workExperience.setLocation(request.getLocation());
        }
        if (request.getStartDate() != null){
            workExperience.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null){
            workExperience.setEndDate(request.getEndDate());
        }
        if (request.getIsCurrentJob() != null){
            workExperience.setIsCurrentJob((request.getIsCurrentJob()));
        }
        if (request.getDescription() != null){
            workExperience.setDescription((request.getDescription()));
        }
        if (request.getTechnologies() != null){
            workExperience.setTechnologies((request.getTechnologies()));
        }
        if (request.getDisplayOrder() != null){
            workExperience.setDisplayOrder((request.getDisplayOrder()));
        }

        return workExperience;
    }
}
