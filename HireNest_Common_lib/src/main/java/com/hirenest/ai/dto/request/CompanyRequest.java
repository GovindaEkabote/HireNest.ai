
package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.CompanySize;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;
import com.hirenest.ai.dto.response.SocialLinkResponse;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyRequest {

    @NotBlank(message = "Company name is required")
    @Size(max = 150, message = "Company name must not exceed 150 characters")
    private String name;

    private String slug;

    @Size(max = 255, message = "Tagline must not exceed 255 characters")
    private String tagline;

    private String description;

    private String logoUrl;

    private String coverImage;

    @Pattern(
            regexp = "^(https?://).+",
            message = "Website must be a valid HTTP or HTTPS URL"
    )
    private String website;

    @Email(message = "Please provide a valid email address")
    private String email;

    private String phone;

    @Pattern(
            regexp = "^(19|20)\\d{2}$",
            message = "Founded year must be a valid year"
    )
    private String foundedYear;

    private CompanySize companySize;

    private CompanyType companyType;

    private IndustryType industryType;

    private String registrationNumber;

    private List<SocialLinkResponse> socialLinks;
}
