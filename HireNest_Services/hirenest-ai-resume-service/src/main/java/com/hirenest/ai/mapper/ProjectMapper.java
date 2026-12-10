package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.ProjectRequest;
import com.hirenest.ai.dto.response.ProjectResponse;
import com.hirenest.ai.model.Project;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class ProjectMapper {

    private final ResumeService resumeService;

    public Project toEntity(Long resumeId, ProjectRequest request){
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }

        return Project.builder()
                .resume(resume)
                .title(request.getTitle())
                .description(request.getDescription())
                .technologies(request.getTechnologies())
                .projectUrl(request.getProjectUrl())
                .sourceCodeUrl(request.getSourceCodeUrl())
                .startDate(request.getStartDate())
                .isOngoing(Boolean.TRUE.equals(request.getIsOngoing()))
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }

    public ProjectResponse toResponse(Project project){
        if (project == null){
            return  null;
        }

        return ProjectResponse.builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(project.getDescription())
                .technologies(project.getTechnologies())
                .projectUrl(project.getProjectUrl())
                .startDate(project.getStartDate())
                .endDate(project.getEndDate())
                .isOngoing(project.getIsOngoing())
                .description(project.getDescription())
                .displayOrder(project.getDisplayOrder())
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }

    public Project toUpdate(Project project, ProjectRequest request) {

        if (request.getTitle() != null) {
            project.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }

        if (request.getTechnologies() != null) {
            project.setTechnologies(request.getTechnologies());
        }

        if (request.getProjectUrl() != null) {
            project.setProjectUrl(request.getProjectUrl());
        }

        if (request.getSourceCodeUrl() != null) {
            project.setSourceCodeUrl(request.getSourceCodeUrl());
        }

        if (request.getStartDate() != null) {
            project.setStartDate(request.getStartDate());
        }

        if (request.getEndDate() != null) {
            project.setEndDate(request.getEndDate());
        }

        if (request.getIsOngoing() != null) {
            project.setIsOngoing(request.getIsOngoing());
        }

        if (request.getDisplayOrder() != null) {
            project.setDisplayOrder(request.getDisplayOrder());
        }

        return project;
    }
}
