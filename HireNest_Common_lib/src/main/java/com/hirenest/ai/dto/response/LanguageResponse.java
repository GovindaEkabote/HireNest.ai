package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.LanguageProficiency;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LanguageResponse {

    private Long id;
    private String languageName;
    private LanguageProficiency proficiency;
    private Integer displayOrder;
    private LocalDateTime createdAt;
}
