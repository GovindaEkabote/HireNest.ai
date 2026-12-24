package com.hirenest.ai.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JobRequirementsRequest {
    private String title;
    private String category;
}
