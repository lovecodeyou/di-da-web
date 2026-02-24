package com.dida.config;

import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerHeaderConfig {
    @Bean
    public OpenApiCustomizer globalHeaderCustomiser() {
        return openApi -> openApi.getPaths().values().forEach(pathItem ->
            pathItem.readOperations().forEach(operation -> {
                Parameter auth = new Parameter()
                    .in("header")
                    .name("Authorization")
                    .description("Bearer <token>")
                    .required(false)
                    .schema(new StringSchema());
                Parameter swaggerAuth = new Parameter()
                    .in("header")
                    .name("swaggerAuth")
                    .description("自测后门 Key: 123456aBB")
                    .required(false)
                    .schema(new StringSchema());
                operation.addParametersItem(auth);
                operation.addParametersItem(swaggerAuth);
            })
        );
    }
}
