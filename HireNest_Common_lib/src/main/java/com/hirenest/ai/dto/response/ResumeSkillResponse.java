package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.ProficiencyLevel;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeSkillResponse {

    private Long Id;
    private String skillName;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearOfExperience;
    private Integer displayOrder;
    private LocalDateTime createdAt;
}
