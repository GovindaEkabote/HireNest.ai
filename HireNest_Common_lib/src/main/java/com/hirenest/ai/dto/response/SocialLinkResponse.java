package com.hirenest.ai.dto.response;

import com.hirenest.ai.domain.SocialPlatform;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialLinkResponse {

    private SocialPlatform socialPlatform;
    private String url;
}
