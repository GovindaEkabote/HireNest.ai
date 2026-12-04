package com.hirenest.ai.domain;

public enum CompanyStatus {
    // Account Status
    ACTIVE,
    INACTIVE,
    PENDING,
    SUSPENDED,
    BLOCKED,
    DEACTIVATED,

    // Verification Status
    NOT_VERIFIED,
    VERIFICATION_PENDING,
    VERIFIED,
    VERIFICATION_REJECTED,

    // Approval Status
    APPROVAL_PENDING,
    APPROVED,
    REJECTED,

    // Business Status
    OPERATIONAL,
    UNDER_MAINTENANCE,
    TEMPORARILY_CLOSED,
    PERMANENTLY_CLOSED,

    // Subscription Status
    FREE,
    TRIAL,
    PREMIUM,
    EXPIRED,

    // Other
    DELETED,
    ARCHIVED

}
