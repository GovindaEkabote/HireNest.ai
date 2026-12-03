package com.hirenest.ai.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "email_change_verification",
        uniqueConstraints = @UniqueConstraint(
                columnNames = "user_id"
        )
)
@Getter
@Setter
public class EmailChangeVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String newEmail;

    @Column(nullable = false)
    private String otpHash;

    @Column(nullable = false)
    private LocalDateTime expiryTime;

    private int attempts;

    private LocalDateTime lastSentAt;
}
