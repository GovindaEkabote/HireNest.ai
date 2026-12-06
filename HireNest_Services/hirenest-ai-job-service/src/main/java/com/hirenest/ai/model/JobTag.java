package com.hirenest.ai.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job_tag")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class JobTag {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String title;
}
