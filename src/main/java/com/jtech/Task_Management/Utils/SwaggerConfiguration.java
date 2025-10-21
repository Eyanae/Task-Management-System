package com.jtech.Task_Management.Utils;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/*@OpenAPIDefinition(
        servers = {
                @Server(
                        description = "VCB",
                        url = "http://localhost:6802"
                ),
                @Server(
                        description = "EMTECH PROD",
                        url = "http://197.155.71.138:6502"
                )
        },
        security = {
                @SecurityRequirement(
                        name = "bearerAuth"
                )
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT auth description",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER

)*/
public class SwaggerConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        Contact myContact = new Contact();
        myContact.setName("Task-Management System");
        myContact.setEmail("eyanaejosphat7@gmail.com");

        Info information = new Info()
                .title("Task-Management System")
                .version("1.0")
                .description("Task-Management System APIs")
                .contact(myContact);

        return new OpenAPI().info(information);
    }
}
