package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.response.ResumeSkillResponse;
import com.hirenest.ai.model.ResumeSkill;

public class ResumeSkillMapper {

    public static ResumeSkillResponse toResponse(ResumeSkill skill){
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
