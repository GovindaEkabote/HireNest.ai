package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.LanguageProficiency;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LanguageRequest {

    @NotBlank(message = "Language Not Blank")
    private String languageName;
    private LanguageProficiency proficiency;
    private Integer displayOrder;
}
