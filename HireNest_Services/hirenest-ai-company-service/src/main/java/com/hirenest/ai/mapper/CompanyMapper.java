
package com.hirenest.ai.mapper;

import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.dto.request.CompanyRequest;
import com.hirenest.ai.dto.response.CompanyResponse;
import com.hirenest.ai.dto.response.SocialLinkResponse;
import com.hirenest.ai.model.Company;
import com.hirenest.ai.model.SocialLink;
import com.hirenest.ai.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CompanyMapper {

    private final CompanyRepository companyServiceRepository;


    public Company toEntity(CompanyRequest request, Long ownerId) {

        if (request == null) {
            return null;
        }

        return Company.builder()
                .name(request.getName())
                .slug(generateUniqueSlug(request.getName()))
                .tagline(request.getTagline())
                .description(request.getDescription())
                .logoUrl(request.getLogoUrl())
                .coverImage(request.getCoverImage())
                .website(request.getWebsite())
                .email(request.getEmail())
                .phone(request.getPhone())
                .foundedYear(request.getFoundedYear())
                .companySize(request.getCompanySize())
                .companyType(request.getCompanyType())
                .industryType(request.getIndustryType())
                .registrationNumber(request.getRegistrationNumber())
                .ownerId(ownerId)
                .status(CompanyStatus.DEACTIVATED)
                .active(true)
                .verifies(false)
                .socialLinks(mapSocialLinks(request.getSocialLinks()))
                .build();
    }



    public CompanyResponse toResponse(Company company) {

        if (company == null) {
            return null;
        }

        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .slug(company.getSlug())
                .tagline(company.getTagline())
                .description(company.getDescription())
                .logoUrl(company.getLogoUrl())
                .coverImage(company.getCoverImage())
                .website(company.getWebsite())
                .email(company.getEmail())
                .phone(company.getPhone())
                .verifies(company.isVerifies())
                .verifiedAt(company.getVerifiedAt())
                .foundedYear(company.getFoundedYear())
                .companySize(company.getCompanySize())
                .companyType(company.getCompanyType())
                .industryType(company.getIndustryType())
                .status(company.getStatus())
                .active(company.getActive())
                .registrationNumber(company.getRegistrationNumber())
                .ownerId(company.getOwnerId())
                .socialLinks(
                        mapSocialLinksToResponse(company.getSocialLinks())
                )
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }


    public  Company updateEntity(
            Company company,
            CompanyRequest request){
        if (company == null || request == null){
            return company;
        }
        if (request.getName() != null){
            company.setName(request.getName());
        }
        if (request.getTagline() != null){
            company.setTagline(request.getTagline());
        }
        if (request.getDescription() != null){
            company.setDescription(request.getDescription());
        }
        if (request.getLogoUrl() != null){
            company.setLogoUrl(request.getLogoUrl());
        }
        if (request.getCoverImage() != null){
            company.setCoverImage(request.getCoverImage());
        }
        if (request.getWebsite() != null) {
            company.setWebsite(request.getWebsite());
        }
        if (request.getEmail() != null) {
            company.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            company.setPhone(request.getPhone());
        }
        if (request.getFoundedYear() != null) {
            company.setFoundedYear(request.getFoundedYear());
        }
        if (request.getCompanySize() != null) {
            company.setCompanySize(request.getCompanySize());
        }
        if (request.getCompanyType() != null) {
            company.setCompanyType(request.getCompanyType());
        }
        if (request.getIndustryType() != null) {
            company.setIndustryType(request.getIndustryType());
        }

        if (request.getRegistrationNumber() != null) {
            company.setRegistrationNumber(request.getRegistrationNumber());
        }

        if (request.getSocialLinks() != null) {
            List<SocialLink> socialLinks = request.getSocialLinks()
                    .stream()
                    .map(link -> new SocialLink(
                            link.getSocialPlatform(),
                            link.getUrl()
                    ))
                    .toList();

            company.setSocialLinks(socialLinks);
        }

        return  company;

    }

    private List<SocialLink> mapSocialLinks(
            List<SocialLinkResponse> socialLinks) {

        if (socialLinks == null || socialLinks.isEmpty()) {
            return List.of();
        }

        return socialLinks.stream()
                .map(link -> SocialLink.builder()
                        .socialPlatform(link.getSocialPlatform())
                        .url(link.getUrl())
                        .build())
                .toList();
    }

    private List<SocialLinkResponse> mapSocialLinksToResponse(
            List<SocialLink> socialLinks) {

        if (socialLinks == null || socialLinks.isEmpty()) {
            return List.of();
        }

        return socialLinks.stream()
                .map(link -> SocialLinkResponse.builder()
                        .socialPlatform(link.getSocialPlatform())
                        .url(link.getUrl())
                        .build())
                .toList();
    }

    private String generateUniqueSlug(String name) {

        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]+", "-");

        if (base.isBlank()) {
            throw new IllegalArgumentException(
                    "Company name cannot generate a valid slug");
        }

        if (!companyServiceRepository.existsByslug(base)) {
            return base;
        }

        int counter = 1;

        while (companyServiceRepository.existsByslug(
                base + "-" + counter)) {
            counter++;
        }

        return base + "-" + counter;
    }
}
