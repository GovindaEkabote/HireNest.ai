package com.hirenest.ai.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobLocationResponse {
    private String address;
    private String city;
    private String country;
    private String state;
    private String zipCode;

}
