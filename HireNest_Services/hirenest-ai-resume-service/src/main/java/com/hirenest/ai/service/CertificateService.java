
package com.hirenest.ai.service;

import com.hirenest.ai.dto.request.CertificateRequest;
import com.hirenest.ai.dto.response.CertificateResponse;
import com.hirenest.ai.model.Certificate;

import java.util.List;

public interface CertificateService {

    CertificateResponse createCertificate(
            Long resumeId,
            Long candidateId,
            CertificateRequest request
    );

    List<CertificateResponse> getCertificateDetails(Long resumeId);

    CertificateResponse updateCertificate(
            Long certificateId,
            Long resumeId,
            Long candidateId,
            CertificateRequest request
    );

    void deleteCertificate(
            Long certificateId,
            Long resumeId,
            Long candidateId
    );

    Certificate getCertificateEntity(Long certificateId);
}
