package com.hirenest.ai.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalInfo {

    private String firstName;
    private String lastName;
    private String headline;

    private String email;
    private String phone;
    private String city;
    private String country;

    private String linkedinUrl;
    private String gitHubUrl;
    private String portfolioUrl;
    private String websiteUrl;


}
