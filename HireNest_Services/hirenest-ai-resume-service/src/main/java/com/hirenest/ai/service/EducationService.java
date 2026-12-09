package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.EducationRequest;
import com.hirenest.ai.dto.response.EducationResponse;
import com.hirenest.ai.model.Education;

import java.util.List;

public interface EducationService {

    EducationResponse create(
            Long resumeId,
            Long candidateId,
            EducationRequest request
            );
    List<EducationResponse> getEducationDetails(Long resumeId);
    EducationResponse updateEducation(
            Long educationId,
            Long resumeId,
            Long candidateId,
            EducationRequest request
    );
    void deleteEducation( Long educationId, Long resumeId,Long candidateId);
    Education getEducationEntity(Long educationId);
}
