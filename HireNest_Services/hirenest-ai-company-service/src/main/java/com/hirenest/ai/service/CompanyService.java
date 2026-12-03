package com.hirenest.ai.service;

import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import com.hirenest.ai.dto.request.CompanyRequest;
import com.hirenest.ai.dto.request.UpdateCompanyVerificationRequest;
import com.hirenest.ai.dto.request.UpdateSocialLinkRequest;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.SocialLinkResponse;
import com.hirenest.ai.model.Company;

import java.util.List;

public interface CompanyService {

    CompanyResponse createCompany(Long ownerId, CompanyRequest request);

    CompanyResponse getCompanyById(Long companyId);

    CompanyResponse getCompanyBySlug(String slug);

    CompanyResponse getMyCompany(Long ownerId);

    List<CompanyResponse> getAllCompanies(CompanyType companyType, IndustryType industryType, CompanyStatus companyStatus);

    CompanyResponse updateCompany(Long ownerId, CompanyRequest request, Long companyId);

    CompanyResponse verifyCompany(Long companyId);

    void deleteCompany(Long companyId, Long ownerId) throws Exception;

    CompanyResponse deactivatedCompany(Long companyId);

    Company getCompanyEntityById(Long id);

}
