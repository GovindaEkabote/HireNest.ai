package com.hirenest.ai.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCompanyVerificationRequest {

    private Boolean active;
}
