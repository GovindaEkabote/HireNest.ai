package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.ApplicationStatus;
import lombok.Data;

@Data
public class UpdateApplicationStatusRequest {

    private ApplicationStatus status;
}
