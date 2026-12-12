package com.app.loans.repositories;

import com.app.loans.entities.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<LoanEntity, Long> {
    Optional<LoanEntity> findByLoanNumber(String loanNumber);
    List<LoanEntity> findAllByCustomerEmail(String customerEmail);
}