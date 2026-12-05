package com.hirenest.ai.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalaryRangeResponse {

    private BigDecimal minSalary;
    private BigDecimal maxSalary;

}
