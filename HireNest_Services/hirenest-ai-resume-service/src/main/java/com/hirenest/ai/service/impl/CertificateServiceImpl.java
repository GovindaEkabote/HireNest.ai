
package com.hirenest.ai.service.impl;

import com.hirenest.ai.dto.request.CertificateRequest;
import com.hirenest.ai.dto.response.CertificateResponse;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.CertificateMapper;
import com.hirenest.ai.model.Certificate;
import com.hirenest.ai.model.Resume;
import com.hirenest.ai.repository.CertificateRepository;
import com.hirenest.ai.service.CertificateService;
import com.hirenest.ai.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final CertificateMapper certificateMapper;
    private final ResumeService resumeService;

    @Override
    public CertificateResponse createCertificate(
            Long resumeId,
            Long candidateId,
            CertificateRequest request
    ) {
        Resume resume = resumeService.getResumeEntity(resumeId);

        assertOwner(resume, candidateId);

        Certificate certificate =
                toEntity(resumeId, request);

        Certificate saved = certificateRepository.save(certificate);

        return certificateMapper.toResponse(saved);
    }

    @Override
    public List<CertificateResponse> getCertificateDetails(Long resumeId) {
        return certificateRepository
                .findByResume_IdOrderByDisplayOrderAsc(resumeId)
                .stream()
                .map(certificateMapper::toResponse)
                .toList();
    }

    @Override
    public CertificateResponse updateCertificate(
            Long certificateId,
            Long resumeId,
            Long candidateId,
            CertificateRequest request
    ) {
        Certificate certificate = getCertificateEntity(certificateId);

        assertOwner(certificate.getResume(), candidateId);
        assertResume(certificate, resumeId);

        Certificate updated = certificateRepository.save(
                certificateMapper.toUpdate(certificate, request)
        );

        return certificateMapper.toResponse(updated);
    }

    @Override
    public void deleteCertificate(
            Long certificateId,
            Long resumeId,
            Long candidateId
    ) {
        Certificate certificate = getCertificateEntity(certificateId);

        assertOwner(certificate.getResume(), candidateId);
        assertResume(certificate, resumeId);

        certificateRepository.delete(certificate);
    }

    @Override
    public Certificate getCertificateEntity(Long certificateId) {
        return certificateRepository.findById(certificateId)
                .orElseThrow(
                        () -> new NotFound("Certificate Details Not Found")
                );
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)) {
            throw new NotFound("Resume Not Found");
        }
    }

    private void assertResume(Certificate certificate, Long resumeId) {
        if (!certificate.getResume().getId().equals(resumeId)) {
            throw new NotFound("Certificate Details Not Found");
        }
    }

    private Certificate toEntity(Long resumeId, CertificateRequest request) {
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
}
