package com.app.accounts.controllers;

import com.app.accounts.dtos.AccountPropertiesDto;
import com.app.accounts.dtos.JavaVersionResponseDto;
import com.app.accounts.dtos.ServiceInfoResponseDto;
import com.app.accounts.services.accounts.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Service Info Rest API", description = "Get Information related to Accounts microservice")
public class ServiceInfoController {
    private final String serviceVersion;
    private final String serviceName;
    private final Environment environment;
    private final AccountPropertiesDto accountProperties;

    public ServiceInfoController(@Value("${service.name}") String serviceName, @Value("${service.version}") String serviceVersion, Environment environment, AccountPropertiesDto accountProperties) {
        this.serviceName= serviceName;
        this.serviceVersion= serviceVersion;
        this.environment= environment;
        this.accountProperties= accountProperties;
    }

    @Operation(summary = "Fetch the Service Info", description = "Fetches the info of the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the services info like the version and name"
    )
    @GetMapping("/service-info")
    public ResponseEntity<ServiceInfoResponseDto> fetchServiceInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ServiceInfoResponseDto(this.serviceName, this.serviceVersion));
    }

    @Operation(summary = "Fetch the Java Version", description = "Fetches the version of java being used in the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the java version"
    )
    @GetMapping("/java-version")
    public ResponseEntity<JavaVersionResponseDto> fetchJavaVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new JavaVersionResponseDto(this.environment.getProperty("JAVA_HOME")));
    }

    @Operation(summary = "Fetch the Account Properties", description = "Fetches the account properties being used in the microservice")
    @ApiResponse(
            responseCode = "200",
            description = "Fetches the account properties"
    )
    @GetMapping("/account-properties")
    public ResponseEntity<AccountPropertiesDto> fetchAccountProperties() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.accountProperties);
    }
}
