package com.itcentrex.adapters.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;


@Configuration
public class SwaggerConfig {
    @Value("${application.version}")
    private String API_VERSION;
    private final String TITLE;
    private static final String SECURITY_SCHEME_NAME = "bearerAuth";


    public SwaggerConfig(@Value("${application.version}") String apiVersion, @Value("${application.title}") String title) {
        TITLE = title;
        API_VERSION = apiVersion;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(
                        List.of(
                                new Server().url("http://localhost:9000").description("Serveur local de developpement"),
                                new Server().url("https://vpos.it-centrex.com").description("Serveur local de developpement")
                        )
                )
                .info(new Info()
                        .title(TITLE)
                        .version(API_VERSION)
                ).components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .in(SecurityScheme.In.HEADER)
                                        .name("Authorization")
                        ))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME));
    }
}
