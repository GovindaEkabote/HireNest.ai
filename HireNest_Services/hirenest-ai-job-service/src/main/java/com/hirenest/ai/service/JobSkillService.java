package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.JobSkillRequest;
import com.hirenest.ai.dto.response.JobSkillResponse;
import com.hirenest.ai.model.JobSkill;

import java.util.List;
import java.util.Set;

public interface JobSkillService {

    JobSkillResponse createSkill(JobSkillRequest jobSkillRequest);
    List<JobSkillResponse> getAllSkills();
    JobSkillResponse getSkillsById(Long id);
    JobSkillResponse updateSkill(Long id, JobSkillRequest request);
    void deleteSkill(Long id);
    Set<JobSkill>  getSkillsByIds(Set<Long> ids);
}
