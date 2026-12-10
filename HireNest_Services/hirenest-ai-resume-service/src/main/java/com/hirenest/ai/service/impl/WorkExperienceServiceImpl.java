package com.hirenest.ai.service.impl;


import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.WorkExperienceResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.WorkExperienceMapper;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.model.WorkExperience;
import com.hirenest.ai.repository.WorkExperienceRepository;
import com.hirenest.ai.service.ResumeService;
import com.hirenest.ai.service.WorkExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkExperienceServiceImpl implements WorkExperienceService {

    private final WorkExperienceRepository workExperienceRepository;
    private final ResumeService resumeService;
    private final WorkExperienceMapper workExperienceMapper;

    @Override
    public WorkExperienceResponse addWorkExperience(Long resumeId, Long candidateId, WorkExperienceRequest request) {
        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        WorkExperience workExperience= toEntity(resumeId, request);
        WorkExperience saved = workExperienceRepository.save(workExperience);
        return workExperienceMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkExperienceResponse> getWorkExperiences(Long resumeId) {

        return workExperienceRepository.findByResumeIdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(workExperienceMapper::toResponse)
                .toList();
    }

    @Override
    public WorkExperienceResponse updateWorkExperience(Long resumeId,Long candidateId, Long workExperienceId, WorkExperienceRequest request) {
        WorkExperience exp = getWorkExperienceEntity(workExperienceId);
        assertOwner(exp.getResume(),candidateId);
        WorkExperience update = workExperienceRepository.save(workExperienceMapper.toUpdate(exp, request));
        return workExperienceMapper.toResponse(update);
    }

    @Override
    public void deleteWorkExperience(Long resumeId, Long workExperienceId, Long candidateId) {
        WorkExperience exp = getWorkExperienceEntity(workExperienceId);
        assertOwner(exp.getResume(),candidateId);
        workExperienceRepository.delete(exp);
    }

    @Override
    public WorkExperience getWorkExperienceEntity(Long workExperienceId) {
        return workExperienceRepository.findById(workExperienceId)
                .orElseThrow(() -> new NotFound("Work Experience Not Found"));
    }


    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private WorkExperience toEntity(Long resumeId,  WorkExperienceRequest request){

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

}
