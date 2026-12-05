package br.edu.ifsc.apilivros.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    private static final String BASIC = "basicAuth";

    @Bean
    public OpenAPI apiLivros() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestão de Livros")
                        .version("1.0.0")
                        .description("CRUD de livros, autores e editoras - Atividade Complementar 4 (Desenvolvimento Web III - IFSC)."))
                // botao "Authorize" do Swagger usa HTTP Basic
                .components(new Components().addSecuritySchemes(BASIC,
                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("basic")))
                .addSecurityItem(new SecurityRequirement().addList(BASIC));
    }
}
