package com.hirenest.ai.dto.request;


import com.hirenest.ai.domain.AiStortListStatus;
import com.hirenest.ai.domain.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationRequest {

    @NotNull(message = "Job ID is required")
    private Long jobId;
    @NotNull(message = "Resume ID is required")
    private Long resumeId;
    @Size(max = 3000, message = "Cover letter must not exceed 3000 characters")
    private String coverLetter;

    private BigDecimal expectedSalary;
    private LocalDate availableFrom;


}
