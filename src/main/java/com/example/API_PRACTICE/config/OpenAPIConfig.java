package com.example.API_PRACTICE.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.beans.JavaBean;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI MyOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("My first REST API")
                        .description("this is practice REST API with spring boot")
                        .version("v1.0.0.0")
                        .contact(new Contact()
                                .name("Aryan")
                                .email("aryankanani57@gmail.com"))
                        .license(new License()
                                .name("MIT License")));

    }
}
