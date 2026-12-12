package com.app.loans.services;

import com.app.loans.dtos.loans.LoanRequestDto;
import com.app.loans.dtos.loans.LoanResponseDto;
import com.app.loans.dtos.loans.UpdateLoanDto;

import java.util.List;

public interface ILoanService {
    List<LoanResponseDto> findAllLoans();
    LoanResponseDto findLoanById(Long id);
    LoanResponseDto findLoanByNumber(String loanNumber);
    List<LoanResponseDto> findAllLoansByCustomerEmail(String customerEmail);
    void createLoan(LoanRequestDto loanRequestDto);
    void updateLoanById(Long id, UpdateLoanDto updateLoanDto);
    void deleteLoan(Long id);
}
