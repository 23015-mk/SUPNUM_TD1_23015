package ma.supnum.td1.servermanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI serverManagementOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Server Management API")
                        .description("REST API pour la gestion et le monitoring des serveurs (TD1)")
                        .version("1.0.0"));
    }
}
