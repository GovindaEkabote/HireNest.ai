package com.hirenest.ai.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new io.swagger.v3.oas.models.info.Info()
                        .title("HireNest AI Job Service API")
                        .version("1.0")
                        .description(
                                "HireNest AI Job Service is an AI-powered recruitment platform " +
                                        "designed to streamline the job search and hiring process. " +
                                        "It provides APIs for job seekers, employers, job postings, " +
                                        "AI-powered job recommendations, resume analysis, skill matching, " +
                                        "and recruitment management. The platform helps candidates discover " +
                                        "relevant career opportunities while enabling employers to find " +
                                        "and connect with suitable talent efficiently."
                        ));
    }
}