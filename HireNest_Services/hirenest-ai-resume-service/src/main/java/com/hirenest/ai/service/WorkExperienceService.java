package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.WorkExperienceRequest;
import com.hirenest.ai.dto.response.WorkExperienceResponse;
import com.hirenest.ai.model.WorkExperience;

import java.util.List;

public interface WorkExperienceService {

    WorkExperienceResponse addWorkExperience(Long resumeId, Long candidateId, WorkExperienceRequest request);
    List<WorkExperienceResponse> getWorkExperiences(Long resumeId);
    WorkExperienceResponse updateWorkExperience(Long resumeId,Long candidateId,Long workExperienceId, WorkExperienceRequest request);
    void deleteWorkExperience(Long resumeId, Long workExperienceId, Long candidateId);
    WorkExperience getWorkExperienceEntity(Long workExperienceId);
}
