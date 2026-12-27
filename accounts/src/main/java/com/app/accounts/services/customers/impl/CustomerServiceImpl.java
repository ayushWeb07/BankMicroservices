package com.app.accounts.services.customers.impl;

import com.app.accounts.dtos.cards.CardResponseDto;
import com.app.accounts.dtos.customers.CustomerDetailsDto;
import com.app.accounts.dtos.customers.CustomerRequestDto;
import com.app.accounts.dtos.customers.CustomerResponseDto;
import com.app.accounts.dtos.loans.LoanResponseDto;
import com.app.accounts.entities.AccountEntity;
import com.app.accounts.entities.CustomerEntity;
import com.app.accounts.exceptions.ResourceAlreadyExistsException;
import com.app.accounts.exceptions.ResourceNotFoundException;
import com.app.accounts.mappers.AccountMapper;
import com.app.accounts.mappers.CustomerMapper;
import com.app.accounts.repositories.AccountRepository;
import com.app.accounts.repositories.CustomerRepository;
import com.app.accounts.services.client.CardsClient;
import com.app.accounts.services.client.LoansClient;
import com.app.accounts.services.customers.ICustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements ICustomerService {
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final CustomerMapper customerMapper;
    private final AccountMapper accountMapper;
    private final CardsClient cardsClient;
    private final LoansClient loansClient;

    @Override
    public List<CustomerResponseDto> findAllCustomers() {
        List<CustomerEntity> customerEntities = this.customerRepository.findAll();

        return customerEntities
                .stream()
                .map(this.customerMapper::toResponseDto)
                .toList();
    }

    @Override
    public CustomerResponseDto findCustomerById(Long id) {
       CustomerEntity customerEntity= this.customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with id: %d", id)));

       return this.customerMapper.toResponseDto(customerEntity);
    }

    @Override
    public CustomerResponseDto findCustomerByEmail(String email) {
        CustomerEntity customerEntity= this.customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with email: %s", email)));

        return this.customerMapper.toResponseDto(customerEntity);
    }

    @Override
    public void createCustomer(CustomerRequestDto customerRequestDto) {
        // check if customer already exists by such email
        Optional<CustomerEntity> optionalCustomer= this.customerRepository.findByEmail(customerRequestDto.email());

        if (optionalCustomer.isPresent()) {
            throw new ResourceAlreadyExistsException(String.format("Customer already exists with email: %s", customerRequestDto.email()));
        }

        CustomerEntity newCustomerEntity= this.customerMapper.toEntity(customerRequestDto);
        this.customerRepository.save(newCustomerEntity);
    }

    @Override
    public void updateCustomerById(Long id, CustomerRequestDto customerRequestDto) {
        // check if customer even exists by such id
        CustomerEntity existingCustomerEntity= this.customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with id: %d", id)));

        if (customerRequestDto.name() != null) {
            existingCustomerEntity.setName(customerRequestDto.name());
        }

        if (customerRequestDto.email() != null) {
            // check if customer already exists by such email
            Optional<CustomerEntity> optionalCustomer= this.customerRepository.findByEmail(customerRequestDto.email());

            if (optionalCustomer.isPresent()) {
                throw new ResourceAlreadyExistsException(String.format("Customer already exists with email: %s", customerRequestDto.email()));
            }

            existingCustomerEntity.setEmail(customerRequestDto.email());
        }

        this.customerRepository.save(existingCustomerEntity);
    }

    @Override
    public void deleteCustomer(Long id) {
        // check if customer even exists by such id
        CustomerEntity existingCustomerEntity= this.customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with id: %d", id)));

        this.customerRepository.delete(existingCustomerEntity);
    }

    @Override
    public CustomerDetailsDto fetchCustomerDetails(String email, String correlationId) {
        // check if customer even exists by such email
        CustomerEntity existingCustomerEntity= this.customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Customer not found with email: %s", email)));

        // fetch the account by the customer id
        AccountEntity existingAccountEntity= this.accountRepository.findByCustomerId(existingCustomerEntity.getId())
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Account not found with customer id: %d", existingCustomerEntity.getId())));

        // fetch the cards of the customer
        ResponseEntity<List<CardResponseDto>> allCardsByCustomerEmail= this.cardsClient.findAllCardsByCustomerEmail(email, correlationId);

        // fetch the loans of the customer
        ResponseEntity<List<LoanResponseDto>> allLoansByCustomerEmail = this.loansClient.findAllLoansByCustomerEmail(email, correlationId);

        // set other properties of the customer details dto
        CustomerDetailsDto customerDetails= this.customerMapper.toDetailsDto(existingCustomerEntity);
        customerDetails.setAccount(this.accountMapper.toResponseDto(existingAccountEntity));
        customerDetails.setCards(allCardsByCustomerEmail.getBody());
        customerDetails.setLoans(allLoansByCustomerEmail.getBody());

        return customerDetails;
    }
}
