package com.app.loans.mappers;

import com.app.loans.dtos.loans.LoanRequestDto;
import com.app.loans.dtos.loans.LoanResponseDto;
import com.app.loans.entities.LoanEntity;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
    public LoanEntity toEntity(LoanRequestDto loanRequestDto) {
        LoanEntity loanEntity= new LoanEntity();

        loanEntity.setCustomerEmail(loanRequestDto.customerEmail());
        loanEntity.setLoanNumber(loanRequestDto.loanNumber());
        loanEntity.setLoanType(loanRequestDto.loanType());
        loanEntity.setTotalLoan(loanRequestDto.totalLoan());
        loanEntity.setAmountPaid(loanRequestDto.amountPaid());
        loanEntity.setOutstandingAmount(loanRequestDto.outstandingAmount());

        return loanEntity;
    }

    public LoanResponseDto toResponseDto(LoanEntity loanEntity) {
        return new LoanResponseDto(
                loanEntity.getId(),
                loanEntity.getCustomerEmail(),
                loanEntity.getLoanNumber(),
                loanEntity.getLoanType(),
                loanEntity.getTotalLoan(),
                loanEntity.getAmountPaid(),
                loanEntity.getOutstandingAmount(),
                loanEntity.getCreatedAt(),
                loanEntity.getUpdatedAt()
        );
    }
}
