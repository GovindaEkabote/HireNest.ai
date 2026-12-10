package com.hirenest.ai.mapper;

import com.hirenest.ai.dto.request.CertificateRequest;
import com.hirenest.ai.dto.response.CertificateResponse;
import com.hirenest.ai.model.Certificate;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class CertificateMapper {

    private final ResumeService resumeService;

    public Certificate toEntity(Long resumeId, CertificateRequest request) {
        Resume resume = resumeService.getResumeEntity(resumeId);

        if (request == null){
            return null;
        }
        return Certificate.builder()
                .resume(resume)
                .name(request.getName())
                .issuingOrganization(request.getIssuingOrganization())
                .expirationDate(request.getExpirationDate())
                .credentialId(request.getCredentialId())
                .credentialUrl(request.getCredentialUrl())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .build();
    }

    public CertificateResponse toResponse(Certificate certificate) {
        if (certificate == null){
            return null;
        }

        return CertificateResponse.builder()
                .id(certificate.getId())
                .name(certificate.getName())
                .issuingOrganization(certificate.getIssuingOrganization())
                .issueDate(certificate.getIssueDate())
                .expirationDate(certificate.getExpirationDate())
                .credentialId(certificate.getCredentialId())
                .credentialUrl(certificate.getCredentialUrl())
                .description(certificate.getDescription())
                .displayOrder(certificate.getDisplayOrder())
                .build();
    }

    public Certificate toUpdate(Certificate certificate, CertificateRequest request) {

        if (request.getName() != null){
            certificate.setName(request.getName());
        }
        if (request.getIssuingOrganization() != null){
            certificate.setIssuingOrganization(request.getIssuingOrganization());
        }

        if (request.getIssueDate() != null){
            certificate.setIssueDate(request.getIssueDate());
        }
        if (request.getExpirationDate() != null){
            certificate.setExpirationDate(request.getExpirationDate());
        }

        if (request.getCredentialId() != null){
            certificate.setCredentialId(request.getCredentialId());
        }
        if (request.getCredentialUrl() != null){
            certificate.setCredentialUrl(request.getCredentialUrl());
        }

        if (request.getDescription() != null){
            certificate.setDescription(request.getDescription());
        }

        if (request.getDisplayOrder() != null){
            certificate.setDisplayOrder(request.getDisplayOrder());
        }
        return certificate;
    }
}
