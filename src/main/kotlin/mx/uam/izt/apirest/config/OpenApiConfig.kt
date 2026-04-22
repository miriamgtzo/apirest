package mx.uam.izt.apirest.config

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType
import io.swagger.v3.oas.annotations.info.Contact
import io.swagger.v3.oas.annotations.info.Info
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.security.SecurityScheme
import org.springframework.context.annotation.Configuration

@Configuration
@OpenAPIDefinition(
    info =
        Info(
            title = "API REST",
            version = "v3",
            description = "API REST básica con Spring y Kotlin implementando OAuth con JWT.",
            contact =
                Contact(
                    name = "Mauricio Miranda, Miriam Gutierrez",
                    url = "https://github.com/mau-m, https://github.com/miriamgtzo",
                    email = "mirandabmau@gmail.com, miriamgtzofc@gmailcom",
                ),
        ),
    security = [SecurityRequirement(name = "bearerAuth")],
)
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT",
)
class OpenApiConfig