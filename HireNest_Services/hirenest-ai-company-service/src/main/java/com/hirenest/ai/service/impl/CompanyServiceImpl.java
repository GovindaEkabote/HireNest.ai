package com.hirenest.ai.service.impl;

import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import com.hirenest.ai.dto.request.CompanyRequest;
import com.hirenest.ai.dto.request.UpdateCompanyVerificationRequest;
import com.hirenest.ai.dto.request.UpdateSocialLinkRequest;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.SocialLinkResponse;
import com.hirenest.ai.exception.ExistException;
import com.hirenest.ai.exception.NotFound;
import com.hirenest.ai.mapper.CompanyMapper;
import com.hirenest.ai.model.Company;
import com.hirenest.ai.repository.CompanyRepository;
import com.hirenest.ai.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyServiceRepository;
    private final CompanyMapper companyMapper;

    @Override
    public CompanyResponse createCompany(Long ownerId, CompanyRequest request) {
        if (companyServiceRepository.existsByOwnerId(ownerId)){
            throw new ExistException("You already have a company registered. Only one company per account is allowed.");
        }
        if (companyServiceRepository.existsByName(request.getName())){
            throw new ExistException("Company already exists. Please choose a different name.");
        }
        if (request.getRegistrationNumber() != null &&
                companyServiceRepository.existsByRegistrationNumber(request.getRegistrationNumber())
        ){
            throw new ExistException("Company Registration already in use. Please choose another registration number..");
        }
        // Convert DTO into Entity
        Company company = companyMapper.toEntity(request, ownerId);

        // Save company
        Company savedCompany = companyServiceRepository.save(company);

        // Convert Entity into Response DTO
        return companyMapper.toResponse(savedCompany);
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(Long companyId) {

        Company company =  companyServiceRepository.findById(companyId)
                .orElseThrow(
                        () ->  new NotFound("Company Not Found")
                );

        return  companyMapper.toResponse(company);
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getMyCompany(Long ownerId) {
        Company company =  companyServiceRepository.findByOwnerId(ownerId)
                .orElseThrow(
                        () ->  new NotFound("Company Not Found")
                );

        return  companyMapper.toResponse(company);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponse> getAllCompanies(
            CompanyType companyType,
            IndustryType industryType,
            CompanyStatus companyStatus) {

        return companyServiceRepository.findByFilters(
                companyType,
                industryType,
                companyStatus)
                .stream()
                .map(companyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CompanyResponse updateCompany(
            Long ownerId,
            CompanyRequest request,
            Long companyId) {

        Company company
                 = getCompanyEntityById(companyId);

        if (!company.getName().equals(request.getName())&&
                companyServiceRepository.existsByName(request.getName())
        ){
            throw new ExistException("Company already Exists. Please choose a different name");
        }
        if (request.getRegistrationNumber() != null
                && companyServiceRepository.existsByRegistrationNumber(request.getRegistrationNumber())
                && !request.getRegistrationNumber().equals(request.getRegistrationNumber())
        ){
            throw new ExistException("Company already Exists. Please choose a different registration number.");
        }
        Company updateCompany = companyMapper.updateEntity(company, request);
        return companyMapper.toResponse(companyServiceRepository.save(updateCompany));
    }

    @Override
    @Transactional
    public CompanyResponse verifyCompany(Long companyId) {
        Company company
                = getCompanyEntityById(companyId);
        company.setStatus(CompanyStatus.ACTIVE);
        company.setVerifies(true);
        company.setVerifiedAt(LocalDateTime.now());
        return companyMapper.toResponse(companyServiceRepository.save(company));
    }

    @Override
    @Transactional
    public void deleteCompany(Long companyId, Long ownerID) throws Exception {
        Company company
                = getCompanyEntityById(companyId);
        assertOwner(company, ownerID);
        companyServiceRepository.delete(company);
    }

    private void assertOwner(Company company, Long ownerID) throws Exception {
        if (!company.getOwnerId().equals(ownerID)){
            throw new Exception("Only company Owner can delete company id");
        }
    }

    @Override
    @Transactional
    public CompanyResponse getCompanyBySlug(String slug) {
        Company company =  companyServiceRepository.findBySlug(slug)
                .orElseThrow(
                        () ->new NotFound("Company Slug Not Found")
                );
        return  companyMapper.toResponse(company);
    }

    @Override
    @Transactional
    public CompanyResponse deactivatedCompany(Long companyId) {

        Company company
                = getCompanyEntityById(companyId);
        company.setStatus(CompanyStatus.SUSPENDED);
        company.setVerifies(false);
        return companyMapper.toResponse(companyServiceRepository.save(company));
    }

    @Override
    @Transactional
    public Company getCompanyEntityById(Long id) {

        return companyServiceRepository.findById(id)
                .orElseThrow(
                        () -> new NotFound("Company not found")
                );
    }
}

