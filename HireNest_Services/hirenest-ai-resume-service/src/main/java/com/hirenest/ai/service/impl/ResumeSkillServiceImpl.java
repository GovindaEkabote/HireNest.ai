package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.ResumeSkillRequest;
import com.hirenest.ai.dto.response.ResumeSkillResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.model.ResumeSkill;
import com.hirenest.ai.repository.ResumeSkillRepository;
import com.hirenest.ai.service.ResumeService;
import com.hirenest.ai.service.ResumeSkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeSkillServiceImpl implements ResumeSkillService {

    private final ResumeSkillRepository resumeSkillRepository;
    private final ResumeService resumeService;

    @Override
    public ResumeSkillResponse createResumeSkill(Long resumeId, Long candidateId, ResumeSkillRequest request) {

        Resume resume= resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);
        ResumeSkill skill = ResumeSkill.builder()
                .resume(resume)
                .skillName(request.getSkillName())
                .proficiencyLevel(request.getProficiencyLevel())
                .yearOfExperience(request.getYearOfExperience())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
        ResumeSkill saved = resumeSkillRepository.save(skill);
        return toResponse(saved);
    }

    @Override
    public List<ResumeSkillResponse> getResumeSkills(Long resumeId) {
        return resumeSkillRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ResumeSkillResponse updateSkill(Long skillId, Long resumeId, Long candidateId, ResumeSkillRequest request) {
        ResumeSkill skill =getResumeSkillEntity(skillId);
        assertOwner(skill.getResume(), candidateId);

        skill.setSkillName(request.getSkillName());
        skill.setProficiencyLevel(request.getProficiencyLevel());
        skill.setYearOfExperience(request.getYearOfExperience());
        if (request.getDisplayOrder() != null){
            skill.setDisplayOrder(request.getDisplayOrder());
        }
        return toResponse(resumeSkillRepository.save(skill));
    }

    @Override
    public void deleteSkill(Long skillId, Long resumeId, Long candidateId) {
        ResumeSkill skill =getResumeSkillEntity(skillId);
        assertOwner(skill.getResume(), candidateId);
        resumeSkillRepository.delete(skill);
    }

    @Override
    public ResumeSkill getResumeSkillEntity(Long skillId) {

        return resumeSkillRepository.findById(skillId)
                .orElseThrow(
                        () -> new NotFound("Resume Not Found with this "+ skillId)
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)){
            throw new NotFound("Resume Not Found");
        }
    }

    private ResumeSkillResponse toResponse(ResumeSkill skill){
        if (skill == null){
            return null;
        }
        return ResumeSkillResponse.builder()
                .Id(skill.getId())
                .skillName(skill.getSkillName())
                .proficiencyLevel(skill.getProficiencyLevel())
                .yearOfExperience(skill.getYearOfExperience())
                .displayOrder(skill.getDisplayOrder())
                .build();
    }
}
