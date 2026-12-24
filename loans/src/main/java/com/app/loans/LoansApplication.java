package com.app.loans;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@ConfigurationPropertiesScan
@EnableJpaAuditing
@OpenAPIDefinition(
        info = @Info(
                title = "Loans Microservice Rest API Doc",
                description = "Official Rest API Doc for the Bank microservices- Loans service",
                version = "v1",
                contact = @Contact(
                        name = "Ayush B.",
                        email = "ayush@b.com",
                        url = "https://www.ayushb.com"
                ),
                license = @License(
                        name = "MIT Licensed"
                )
        )
)
public class LoansApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoansApplication.class, args);
    }

}
