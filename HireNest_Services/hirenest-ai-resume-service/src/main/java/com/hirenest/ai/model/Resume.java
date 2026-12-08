package com.hirenest.ai.model;

import com.hirenest.ai.domain.ResumeTemplate;
import com.hirenest.ai.domain.ResumeVisibility;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "resume")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long candidateId;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResumeTemplate template=ResumeTemplate.PROFESSIONAL;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResumeVisibility visibility= ResumeVisibility.PUBLIC;

    @Column(nullable = false)
    private Boolean isDefault=false;

    @Embedded
    private PersonalInfo personalInfo;

    private String summary;

    private Integer completionScore=0;

    private Boolean active=true;

    @CreationTimestamp
    @Column(nullable = false, updatable = true)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;


}
