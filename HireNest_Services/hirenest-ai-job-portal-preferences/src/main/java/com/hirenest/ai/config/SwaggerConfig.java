package com.hirenest.ai.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public  OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new io.swagger.v3.oas.models.info.Info()
                        .title("HireNest AI Job Application Preferences Service API")
                        .version("1.0")
                        .description("Job Application Preferences - is an organization that provides intangible work, expertise, or support—like consulting, IT, accounting, maintenance, or staffing—instead of physical goods "));
    }
}
