package com.hirenest.ai.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AwardRequest {
    private String title;
    private String issuer;
    private String awardDate;
    private String description;
    private Integer displayOrder;
}
