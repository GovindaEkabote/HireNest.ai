package com.hirenest.ai.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AiTextResponse {

    private String content;
    private LocalDateTime generatedAtl = LocalDateTime.now();

}
