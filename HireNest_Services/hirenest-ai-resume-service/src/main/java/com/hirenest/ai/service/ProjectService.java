package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.request.ProjectRequest;
import com.hirenest.ai.dto.response.ProjectResponse;
import com.hirenest.ai.model.Project;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(Long resumeId,
                                  Long candidateId,
                                  ProjectRequest request
    );

    List<ProjectResponse> getProjectDetails(Long projectId);

    ProjectResponse updateEducation(
            Long projectId,
            Long resumeId,
            Long candidateId,
            ProjectRequest request
    );

    void deleteProject(Long projectId,
                       Long resumeId,
                       Long candidateId);

    Project getProjectEntity(Long projectId);
}
