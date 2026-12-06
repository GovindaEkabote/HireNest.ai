package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.SkillCategory;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobSkillRequest {

    private String name;
    private SkillCategory category;
}
