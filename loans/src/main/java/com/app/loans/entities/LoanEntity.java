package com.app.loans.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "loans")
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class LoanEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_email", nullable = false, length = 50)
    private String customerEmail;

    @Column(name = "loan_number", nullable = false, length = 100)
    private String loanNumber;

    @Column(name = "loan_type", nullable = false, length = 100)
    private String loanType;

    @Column(name = "total_loan", nullable = false)
    private Long totalLoan;

    @Column(name = "amount_paid", nullable = false)
    private Long amountPaid;

    @Column(name = "outstanding_amount", nullable = false)
    private Long outstandingAmount;
}
