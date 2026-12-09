package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.ResumeSkillRequest;
import com.hirenest.ai.dto.response.ResumeSkillResponse;
import com.hirenest.ai.model.ResumeSkill;

import java.util.List;

public interface ResumeSkillService {

    ResumeSkillResponse createResumeSkill(Long resumeId, Long candidateId, ResumeSkillRequest request);
    List<ResumeSkillResponse> getResumeSkills(Long resumeId);

    ResumeSkillResponse updateSkill(
            Long skillId,
            Long resumeId,
            Long candidateId,
            ResumeSkillRequest resumeSkillRequest
    );

    void deleteSkill(Long skillId, Long resumeId, Long candidateId);
    ResumeSkill getResumeSkillEntity(Long skillId);
    }
