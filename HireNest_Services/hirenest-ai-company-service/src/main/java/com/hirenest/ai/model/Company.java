package com.hirenest.ai.model;


import com.hirenest.ai.domain.CompanySize;
import com.hirenest.ai.domain.CompanyStatus;
import com.hirenest.ai.domain.CompanyType;
import com.hirenest.ai.domain.IndustryType;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "company"
)
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String name;

    @Column(unique = true, length = 180)
    private String slug;

    @Column(length = 255)
    private String tagline;

    @Column(columnDefinition = "TEXT")
    private String description;
    private String logoUrl;
    private String coverImage;
    private String website;
    private String email;
    private String phone;
    private String foundedYear;

    @Enumerated(EnumType.STRING)
    private CompanySize companySize;

    @Enumerated(EnumType.STRING)
    private CompanyType companyType;

    @Enumerated(EnumType.STRING)
    private IndustryType industryType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private CompanyStatus status = CompanyStatus.DEACTIVATED;

    @Column(nullable = false)
    private boolean verifies = false;

    @Column(unique = true)
    private String registrationNumber;

    @Column(nullable = false, unique = true)
    private Long ownerId;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable
    private List<SocialLink> socialLinks = new ArrayList<>();

    private Boolean active = true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;


    private LocalDateTime verifiedAt;

}
