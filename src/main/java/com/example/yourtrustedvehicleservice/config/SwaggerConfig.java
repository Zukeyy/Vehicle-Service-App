package com.example.yourtrustedvehicleservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Your Trusted Vehicle Repair Hub with Location-Based Services and Customer Reviews")
                        .version("1.0")
                        .description("Your Trusted Vehicle Repair Hub with Location-Based Services and Customer Reviews")
                        .contact(new Contact()
                                .name("Support Team")
                                .email("support@couponplatform.com")
                                .url("https://couponplatform.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}