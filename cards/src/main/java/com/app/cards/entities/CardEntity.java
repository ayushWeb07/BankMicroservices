package com.app.cards.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cards")
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
public class CardEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_email", nullable = false, length = 50)
    private String customerEmail;

    @Column(name = "card_number", nullable = false, length = 100)
    private String cardNumber;

    @Column(name = "card_type", nullable = false, length = 100)
    private String cardType;

    @Column(name = "total_limit", nullable = false)
    private Long totalLimit;

    @Column(name = "amount_used", nullable = false)
    private Long amountUsed;

    @Column(name = "available_amount", nullable = false)
    private Long availableAmount;
}
