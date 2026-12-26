package com.app.accounts;

import com.app.accounts.services.client.CardsClient;
import com.app.accounts.services.client.LoansClient;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ConfigurationPropertiesScan
@ImportHttpServices(group = "cards", types = CardsClient.class)
@ImportHttpServices(group = "loans", types = LoansClient.class)
@EnableJpaAuditing
@OpenAPIDefinition(
    info = @Info(
            title = "Accounts Microservice Rest API Doc",
            description = "Official Rest API Doc for the Bank microservices- Account service",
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
public class AccountsApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountsApplication.class, args);
    }

}
