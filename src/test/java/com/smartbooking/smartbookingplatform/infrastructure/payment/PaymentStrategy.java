package com.smartbooking.smartbookingplatform.infrastructure.payment;

public interface PaymentStrategy {
    void pay(double amount);
}