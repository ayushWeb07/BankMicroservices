package com.app.accounts.services.customers;

import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;

import java.util.List;

public interface ICustomerService {
    List<CustomerResponseDto> findAllCustomers();
    CustomerResponseDto findCustomerById(Long id);
    void createCustomer(CustomerRequestDto customerRequestDto);
    CustomerResponseDto updateCustomerById(Long id, CustomerRequestDto customerRequestDto);
    void deleteCustomer(Long id);
}
