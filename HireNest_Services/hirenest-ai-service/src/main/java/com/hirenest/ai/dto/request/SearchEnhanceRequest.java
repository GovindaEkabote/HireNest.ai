package com.hirenest.ai.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SearchEnhanceRequest {

    @NotBlank(message = "Query Required for Job")
    private String query;
}
