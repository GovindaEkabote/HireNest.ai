package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.CreateResumeRequest;
import com.hirenest.ai.dto.response.PersonalInfoResponse;
import com.hirenest.ai.dto.response.ResumeResponse;
import com.hirenest.ai.model.PersonalInfo;
import com.hirenest.ai.model.Resume;

import java.util.List;

public interface ResumeService {

    ResumeResponse createResume(Long candidateId , CreateResumeRequest request);
    ResumeResponse getMyResumeById(Long resumeId, Long candidateId);
    List<ResumeResponse> getMyResumes(Long candidateId);
    ResumeResponse updatePersonalInfo(Long resumeId, Long candidateId, PersonalInfoResponse info);
    ResumeResponse updateSummary(Long resumeId, Long candidateId,String summary);
    ResumeResponse setDefaultResume(Long resumeId, Long candidateId);
    void deleteResume(Long resumeId, Long candidateId);
    Resume getResumeEntity(Long resumeId);
}
