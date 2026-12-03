package com.hirenest.ai.model;


import com.hirenest.ai.domain.SocialPlatform;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SocialLink {

    private SocialPlatform socialPlatform;
    private String url;

}
