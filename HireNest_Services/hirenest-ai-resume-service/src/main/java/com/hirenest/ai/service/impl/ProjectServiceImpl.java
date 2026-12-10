package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.ProjectRequest;
import com.hirenest.ai.dto.response.ProjectResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.ProjectMapper;
import com.hirenest.ai.model.Project;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.ProjectRepository;
import com.hirenest.ai.service.ProjectService;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;
    private final ResumeService resumeService;

    @Override
    public ProjectResponse createProject(Long resumeId, Long candidateId, ProjectRequest request) {
        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        Project project = toEntity(resumeId,request);
        Project saved = projectRepository.save(project);
        return projectMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public List<ProjectResponse> getProjectDetails(Long resumeId) {
        return projectRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(projectMapper::toResponse)
                .toList();
    }

    @Override
    public ProjectResponse updateEducation(Long projectId, Long resumeId, Long candidateId, ProjectRequest request) {
        Project project= getProjectEntity(projectId);
        assertOwner(project.getResume(), candidateId);
        Project update = projectRepository.save(projectMapper.toUpdate(project, request));
        return projectMapper.toResponse(update);
    }

    @Override
    public void deleteProject(Long projectId, Long resumeId, Long candidateId) {
        Project project= getProjectEntity(projectId);
        assertOwner(project.getResume(), candidateId);
        projectRepository.delete(project);
    }

    @Override
    public Project getProjectEntity(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(
                        () -> new NotFound("Project Not Found")
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private Project toEntity(Long resumeId, ProjectRequest request){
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
}
