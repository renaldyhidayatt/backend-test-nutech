package com.nutech.renaldyhidayatt.simsppob.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration
public class OpenApiConfig {

        @Value("${ppob.openapi.dev-url}")
        private String devUrl;

        @Value("${ppob.openapi.prod-url}")
        private String prodUrl;

        @Value("${ppob.openapi.terms}")
        private String terms;

        @Value("${ppob.openapi.contact}")
        private String mycontact;

        @Value("${ppob.openapi.license}")
        private String license;

        private final Environment env;

        private static final String SECURITY_SCHEME_NAME = "Bearer Authentication";

        @Bean
        public OpenAPI ppobOpenAPI() {
                String activeProfile = env.getProperty("spring.profiles.active", "dev");

                String serverUrl = activeProfile.equals("prod") ? prodUrl : devUrl;
                String description = activeProfile.equals("prod") ? "API server untuk environment Production"
                                : "API server untuk environment Development";

                Server server = new Server()
                                .url(serverUrl)
                                .description(description);

                Contact contact = new Contact()
                                .name("Renaldy Hidayat")
                                .email("renaldyhidayatt@gmail.com")
                                .url(mycontact);

                License mitLicense = new License()
                                .name("Lisensi MIT")
                                .url(license);

                Info info = new Info()
                                .title("API Contract SIMS PPOB - NuTech")
                                .version("1.0")
                                .description("Documentation for Take Home Test API")
                                .termsOfService(terms)
                                .contact(contact)
                                .license(mitLicense);

                return new OpenAPI()
                                .info(info)
                                .servers(List.of(server))
                                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                                .schemaRequirement(SECURITY_SCHEME_NAME, createSecurityScheme());
        }

        private SecurityScheme createSecurityScheme() {
                return new SecurityScheme()
                                .name(SECURITY_SCHEME_NAME)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Masukkan token JWT Anda dengan format: Bearer <token>")
                                .in(SecurityScheme.In.HEADER);
        }
}