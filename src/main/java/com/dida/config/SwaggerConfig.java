package com.dida.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI 配置
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        // 定义安全方案名称（Key）
        String authSchemeName = "Authorization";
        String swaggerAuthSchemeName = "swaggerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("TaskFlow API")
                        .description("滴答清单后端接口文档")
                        .version("1.0.0"))
                // 添加全局安全需求
                // 1. 允许使用 Authorization (Bearer Token)
                .addSecurityItem(new SecurityRequirement().addList(authSchemeName))
                // 2. 允许使用 swaggerAuth (API Key)
                .addSecurityItem(new SecurityRequirement().addList(swaggerAuthSchemeName))
                .components(new Components()
                        // 配置 Authorization 头
                        .addSecuritySchemes(authSchemeName,
                                new SecurityScheme()
                                        .name("Authorization") // 请求头名称
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT"))
                        // 配置 swaggerAuth 头
                        .addSecuritySchemes(swaggerAuthSchemeName,
                                new SecurityScheme()
                                        .name("swaggerAuth") // 请求头名称
                                        .type(SecurityScheme.Type.APIKEY)
                                        .in(SecurityScheme.In.HEADER)
                                        .description("自测后门 Key: 123456aBB")));
    }
}
