package com.klef.ms.sdp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Application Service API")
                        .version("1.0")
                        .description("REST API Documentation for Job Portal Application Service")
                        .contact(new Contact()
                                .name("ONLINE JOB MANAGEMENT PORTAL")
                                .email("application@example.com")));
    }
}