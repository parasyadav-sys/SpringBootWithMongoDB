package com.paras.FirstProject;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class Config {
//
    @Bean
    public OpenAPI openAPI()
    {
        return new OpenAPI().info(
                new Info().title("Student API")
                        .version("1.0")
                        .description("API documentation for Student management").contact(new Contact()
                        .email("paras.yadav@techqware.com")
                        .name("paras yadav")
                                .url("https://paras-yadav-portfolio.netlify.app").url( "https://github.com/pyadav-stack"))
                        .description("Crud operation using spring boot and mongodb ")
                        .summary("Crud operation using spring boot and mongodb ")
                        .version("3.5"))
                .servers(Arrays.asList(new Server().url("http://localhost:8081/Student").description("live server"),new Server().url("http://localhost:8082/Student").description("local server")))
                .tags(Arrays.asList(new Tag().name("students").description("student API")));
    }
}
