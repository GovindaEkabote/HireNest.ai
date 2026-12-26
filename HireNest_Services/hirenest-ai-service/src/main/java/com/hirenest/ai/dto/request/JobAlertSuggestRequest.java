package com.hirenest.ai.dto.request;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class JobAlertSuggestRequest {

    private List<String> skills;
    private String experienceLevel;
    private List<String> previousJobTitle;
    private List<String> education;
}
