package com.hirenest.ai.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class JobAlertSuggestResponse {

    private List<String> suggestKeywords;
    private List<String> suggestLocation;
    private List<String> suggestJobType;
    private List<String> suggestWorkMode;
    private List<String> suggestExperienceLevels;
    private List<String> suggestIndustries;
    private String reasoning;


}
