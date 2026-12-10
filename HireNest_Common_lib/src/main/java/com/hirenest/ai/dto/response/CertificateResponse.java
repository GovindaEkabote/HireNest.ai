package com.hirenest.ai.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateResponse {

    private Long id;
    private String name;
    private String issuingOrganization;
    private String issueDate;
    private String expirationDate;
    private String credentialId;
    private String credentialUrl;
    private String description;
    private Integer displayOrder;
}
