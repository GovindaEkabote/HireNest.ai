package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VerifyEmailOtpRequest {

    @NotBlank
    private String otp;
    private String currentEmail;

}
