package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.ResumeTemplate;
import com.hirenest.ai.domain.ResumeVisibility;
import com.hirenest.ai.dto.response.PersonalInfoResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateResumeRequest {

  @NotBlank(message = "Resume Title is required")
    private String title;
    private ResumeTemplate template;
    private ResumeVisibility visibility;
    private Boolean isDefault;

}
