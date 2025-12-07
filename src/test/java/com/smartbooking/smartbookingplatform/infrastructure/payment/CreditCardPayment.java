package com.smartbooking.smartbookingplatform.infrastructure.payment;

import org.springframework.stereotype.Service;

@Service
public class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("💳 Paiement par carte : " + amount + " €");
    }
}