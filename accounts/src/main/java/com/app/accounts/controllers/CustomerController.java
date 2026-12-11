package com.app.accounts.controllers;

import com.app.accounts.dtos.ClientResponseDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.services.customers.ICustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/customers", produces = {MediaType.APPLICATION_JSON_VALUE})
@RequiredArgsConstructor
@Validated
public class CustomerController {
    private final ICustomerService customerService;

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

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> findAllCustomers() {
        List<CustomerResponseDto> customers = this.customerService.findAllCustomers();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> findCustomerById(@PathVariable("id") @Positive Long id) {
        CustomerResponseDto customerResponse= this.customerService.findCustomerById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerResponse);
    }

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
}
