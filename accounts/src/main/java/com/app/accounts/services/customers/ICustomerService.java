package com.app.accounts.services.customers;

import com.app.accounts.dtos.customers.CustomerDetailsDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;

import java.util.List;

public interface ICustomerService {
    List<CustomerResponseDto> findAllCustomers();
    CustomerResponseDto findCustomerById(Long id);
    CustomerResponseDto findCustomerByEmail(String email);
    void createCustomer(CustomerRequestDto customerRequestDto);
    void updateCustomerById(Long id, CustomerRequestDto customerRequestDto);
    void deleteCustomer(Long id);
    CustomerDetailsDto fetchCustomerDetails(String email, String correlationId);
}
