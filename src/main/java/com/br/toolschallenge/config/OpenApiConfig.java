package com.br.toolschallenge.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ToolsChallenge - API de Pagamentos")
                        .version("1.0.0")
                        .description("API REST para processamento, consulta e estorno de transações com cartão de crédito."));
    }
}
