package com.hirenest.ai.dto.response;

import lombok.Data;

@Data
public class SalaryRangeResponses {

    private Long minSalary;
    private Long maxSalary;
    private String currency;
    private String period;
    private String marketInsight;
}
