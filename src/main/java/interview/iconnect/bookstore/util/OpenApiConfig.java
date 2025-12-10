package interview.iconnect.bookstore.util; 

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // 1. Info Umum (Judul & Versi)
                .info(new Info()
                        .title("Bookstore API Interview")
                        .version("1.0")
                        .description("Dokumentasi API untuk Bookstore"))
                
                // 2. Menambahkan Tombol Authorize Global
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                
                // 3. Mendefinisikan Tipe Keamanan (JWT Bearer)
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .name("bearerAuth")));
    }
}