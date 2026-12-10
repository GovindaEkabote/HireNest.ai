package com.hirenest.ai.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AwardResponse {

    private Long id;
    private String title;
    private String issuer;
    private String awardDate;
    private String description;
    private Integer displayOrder;
}
