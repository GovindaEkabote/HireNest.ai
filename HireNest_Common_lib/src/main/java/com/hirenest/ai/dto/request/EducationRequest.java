package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationRequest {

    @NotBlank
    private String institutionName;

    @NotBlank
    private String degree;


    private String fieldOfStudy;
    private String grade;

    @NotNull
    private LocalDate startDate;
    private LocalDate endDate;

    @Builder.Default
    private Boolean isCurrentlyStudying =false;

    private String description;
    private Integer displayOrder;
}
