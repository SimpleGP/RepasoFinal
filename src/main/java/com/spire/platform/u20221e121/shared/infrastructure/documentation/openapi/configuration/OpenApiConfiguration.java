package com.spire.platform.u20221e121.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the public description of the Spire REST API.
 *
 * @author u20221e121
 */
@Configuration
public class OpenApiConfiguration {

    /** Creates the OpenApiConfiguration base component. */
    public OpenApiConfiguration() {
    }


    /**
     * Builds the API metadata consumed by SpringDoc and Swagger UI.
     *
     * @param title API display title
     * @param description purpose of the application
     * @param version API version
     * @return the OpenAPI description shared by all REST endpoints
     */
    @Bean
    public OpenAPI spirePlatformOpenApi(
            @Value("${documentation.application.title}") String title,
            @Value("${documentation.application.description}") String description,
            @Value("${documentation.application.version}") String version) {
        return new OpenAPI().info(new Info()
                .title(title)
                .description(description)
                .version(version));
    }
}
