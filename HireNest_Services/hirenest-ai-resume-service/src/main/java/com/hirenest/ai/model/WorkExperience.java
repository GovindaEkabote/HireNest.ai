package com.hirenest.ai.model;

import com.hirenest.ai.domain.JobType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "work_experience")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class WorkExperience {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Resume resume;

    @Column(nullable = false)
    private String companyName;

    private String companyLogoUrl;

    @Column(nullable = false)
    private String jobTitle;

    @Enumerated(EnumType.STRING)
    private JobType employmentType;


}
