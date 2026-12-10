package com.hirenest.ai.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "certificates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @Column(nullable = false)
    private String name;

    private String issuingOrganization;

    private String issueDate;

    private String expirationDate;

    private String credentialId;

    private String credentialUrl;

    @Column(length = 1000)
    private String description;

    private Integer displayOrder=0;
}
