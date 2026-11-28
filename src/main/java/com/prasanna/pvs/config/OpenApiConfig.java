
package com.prasanna.pvs.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI paymentValidationOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Payment Validation Service API")
                        .description(
                                "REST API for validating payment requests before payment processing."
                        )
                        .version("1.0.0"));
    }
}
