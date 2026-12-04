package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.CompanySize;
import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {

    private Long id;
    private String name;
    private String slug;
    private String tagline;
    private String description;
    private String logoUrl;
    private String coverImage;
    private String website;
    private String email;
    private String phone;
    private boolean verifies;
    private String foundedYear;

    private CompanySize companySize;
    private CompanyType companyType;
    private IndustryType industryType;
    private CompanyStatus status;
    private Boolean active;

    private String registrationNumber;
    private Long ownerId;
    private List<SocialLinkResponse> socialLinks ;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime verifiedAt;
}
