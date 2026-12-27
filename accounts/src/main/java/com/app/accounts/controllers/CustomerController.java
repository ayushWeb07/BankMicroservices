package com.app.accounts.controllers;

import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.customers.CustomerDetailsDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.services.customers.ICustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/customers", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "Customers Rest API", description = "CRUD operations related to Customers")
public class CustomerController {
    private final ICustomerService customerService;
    private final Logger logger;

    public CustomerController(ICustomerService customerService) {
        this.customerService= customerService;
        this.logger= LoggerFactory.getLogger(CustomerController.class);
    }

    @Operation(summary = "Create a Customer", description = "Create and validate customer by taking input from request body")
    @ApiResponse(
            responseCode = "201",
            description = "Successfully created the new customer"
    )
    @PostMapping
    public ResponseEntity<ClientResponseDto> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequestDto) {
        this.customerService.createCustomer(customerRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
            HttpStatus.CREATED.toString(),
    "Successfully created the new customer"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientResponse);
    }


    @Operation(summary = "Find all Customers", description = "Fetch all the customers")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched all the customers"
    )
    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> findAllCustomers() {
        List<CustomerResponseDto> customers = this.customerService.findAllCustomers();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customers);
    }


    @Operation(summary = "Search Customer by Email", description = "Fetch a single customer by email")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the customer by email"
    )
    @GetMapping("/search")
    public ResponseEntity<CustomerResponseDto> findCustomerByEmail(@RequestParam @Size(min = 3, max = 50, message = "Email must have 3-50 characters") @Email(message = "Email must be in valid format") String email) {
        CustomerResponseDto customerResponse= this.customerService.findCustomerByEmail(email);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerResponse);
    }


    @Operation(summary = "Find Customer by Id", description = "Fetch a single customer by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the customer by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> findCustomerById(@PathVariable("id") @Positive Long id) {
        CustomerResponseDto customerResponse= this.customerService.findCustomerById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerResponse);
    }


    @Operation(summary = "Update Customer by Id", description = "Partially update customer by id, taking input from request body")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully updated the existing customer"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ClientResponseDto> updateCustomerById(@PathVariable("id") @Positive Long id, @Valid @RequestBody CustomerRequestDto customerRequestDto) {
        this.customerService.updateCustomerById(id, customerRequestDto);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully updated the existing customer"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    
    @Operation(summary = "Delete Customer by Id", description = "Delete customer by id from request params")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully deleted the customer"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ClientResponseDto> deleteCustomer(@PathVariable("id") @Positive Long id) {
        this.customerService.deleteCustomer(id);

        ClientResponseDto clientResponse= new ClientResponseDto(
                HttpStatus.OK.toString(),
                "Successfully deleted the customer"
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clientResponse);
    }

    @Operation(summary = "Fetch Customer Details by Email", description = "Fetch customer details by email")
    @ApiResponse(
            responseCode = "200",
            description = "Successfully fetched the customer details by email"
    )
    @GetMapping("/customer-details")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@RequestParam @Size(min = 3, max = 50, message = "Email must have 3-50 characters") @Email(message = "Email must be in valid format") String email, @RequestHeader("correlation-id") String correlationId) {
        this.logger.debug("correlation-id: {}", correlationId);
        CustomerDetailsDto customerDetails= this.customerService.fetchCustomerDetails(email, correlationId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerDetails);
    }
}
