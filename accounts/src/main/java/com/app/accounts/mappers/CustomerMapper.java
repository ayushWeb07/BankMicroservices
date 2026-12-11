package com.app.accounts.mappers;

import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.entities.CustomerEntity;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerEntity toEntity(CustomerRequestDto customerRequestDto) {
        CustomerEntity customerEntity= new CustomerEntity();
        customerEntity.setName(customerRequestDto.name());
        customerEntity.setEmail(customerRequestDto.email());

        return customerEntity;
    }

    public CustomerResponseDto toResponseDto(CustomerEntity customerEntity) {
        return new CustomerResponseDto(
                customerEntity.getId(),
                customerEntity.getName(),
                customerEntity.getEmail(),
                customerEntity.getCreatedAt(),
                customerEntity.getUpdatedAt());
    }
}
