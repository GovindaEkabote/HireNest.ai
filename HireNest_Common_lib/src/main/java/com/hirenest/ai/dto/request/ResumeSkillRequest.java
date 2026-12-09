package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.ProficiencyLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeSkillRequest {

    @NotBlank(message = "Resume Skill Can not be Blank")
    private String skillName;
    @NotNull(message = "Proficiency Level is required")
    private ProficiencyLevel proficiencyLevel;
    @Min(value = 0, message = "Year of Experience can not be negative")
    private Integer yearOfExperience;
    private Integer displayOrder;
}
