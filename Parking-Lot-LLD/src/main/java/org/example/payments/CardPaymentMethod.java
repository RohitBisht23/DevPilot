package org.example.payments;

public class CardPaymentMethod implements PaymentMethods{
    @Override
    public void pay(double amount) {
        System.out.println("Paid amount using card :"+amount);
    }
}
