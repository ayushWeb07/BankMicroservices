package com.app.loans.services.impl;

import com.app.loans.dtos.loans.LoanRequestDto;
import com.app.loans.dtos.loans.LoanResponseDto;
import com.app.loans.dtos.loans.UpdateLoanDto;
import com.app.loans.entities.LoanEntity;
import com.app.loans.exceptions.ResourceAlreadyExistsException;
import com.app.loans.exceptions.ResourceNotFoundException;
import com.app.loans.mappers.LoanMapper;
import com.app.loans.repositories.LoanRepository;
import com.app.loans.services.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements ILoanService {
    private final LoanRepository loanRepository;
    private final LoanMapper loanMapper;

    @Override
    public List<LoanResponseDto> findAllLoans() {
        List<LoanEntity> loanEntities = this.loanRepository.findAll();

        return loanEntities
                .stream()
                .map(this.loanMapper::toResponseDto)
                .toList();
    }

    @Override
    public LoanResponseDto findLoanById(Long id) {
        LoanEntity loanEntity = this.loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Loan not found with id: %d", id)));

        return this.loanMapper.toResponseDto(loanEntity);
    }

    @Override
    public LoanResponseDto findLoanByNumber(String loanNumber) {
        LoanEntity loanEntity = this.loanRepository.findByLoanNumber(loanNumber)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Loan not found with number: %s", loanNumber)));

        return this.loanMapper.toResponseDto(loanEntity);
    }

    @Override
    public List<LoanResponseDto> findAllLoansByCustomerEmail(String customerEmail) {
        List<LoanEntity> loanEntities = this.loanRepository.findAllByCustomerEmail(customerEmail);

        return loanEntities
                .stream()
                .map(this.loanMapper::toResponseDto)
                .toList();
    }

    @Override
    public void createLoan(LoanRequestDto loanRequestDto) {
        // check if loan already exists by such loanNumber
        Optional<LoanEntity> optionalLoan= this.loanRepository.findByLoanNumber(loanRequestDto.loanNumber());

        if (optionalLoan.isPresent()) {
            throw new ResourceAlreadyExistsException(String.format("Loan already exists with number: %s", loanRequestDto.loanNumber()));
        }

        LoanEntity newLoanEntity= this.loanMapper.toEntity(loanRequestDto);
        this.loanRepository.save(newLoanEntity);
    }

    @Override
    public void updateLoanById(Long id, UpdateLoanDto updateLoanDto) {
        // check if loan even exists by such id
        LoanEntity existingLoanEntity = this.loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Loan not found with id: %d", id)));

        if (updateLoanDto.loanNumber() != null) {
            // check if loan already exists by such loanNumber
            Optional<LoanEntity> optionalLoan= this.loanRepository.findByLoanNumber(updateLoanDto.loanNumber());

            if (optionalLoan.isPresent()) {
                throw new ResourceAlreadyExistsException(String.format("Loan already exists with number: %s", updateLoanDto.loanNumber()));
            }

            existingLoanEntity.setLoanNumber(updateLoanDto.loanNumber());
        }

        if (updateLoanDto.loanType() != null) {
            existingLoanEntity.setLoanType(updateLoanDto.loanType());
        }

        if (updateLoanDto.totalLoan() != null) {
            existingLoanEntity.setTotalLoan(updateLoanDto.totalLoan());
        }

        if (updateLoanDto.amountPaid() != null) {
            existingLoanEntity.setAmountPaid(updateLoanDto.amountPaid());
        }

        if (updateLoanDto.outstandingAmount() != null) {
            existingLoanEntity.setOutstandingAmount(updateLoanDto.outstandingAmount());
        }

        this.loanRepository.save(existingLoanEntity);
    }

    @Override
    public void deleteLoan(Long id) {
        LoanEntity existingLoanEntity = this.loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Loan not found with id: %d", id)));

        this.loanRepository.delete(existingLoanEntity);
    }
}
