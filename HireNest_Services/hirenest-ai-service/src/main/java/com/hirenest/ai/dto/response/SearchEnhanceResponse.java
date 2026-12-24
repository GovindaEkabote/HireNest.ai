package com.hirenest.ai.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SearchEnhanceResponse {

    private List<String> keywords;
    private List<String> locations;
    private List<String> jobTypes;
    private List<String> workMode;
    private List<String> experienceLevel;
    private List<String> skills;
}
