package com.hirenest.ai.dto.request;

import com.hirenest.ai.domain.SocialPlatform;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateSocialLinkRequest {

    private SocialPlatform socialPlatform;
    private String url;
}
