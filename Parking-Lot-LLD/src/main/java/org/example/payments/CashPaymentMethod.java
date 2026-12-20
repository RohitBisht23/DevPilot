package org.example.payments;

public class CashPaymentMethod implements PaymentMethods{
    @Override
    public void pay(double amount) {
        System.out.println("Cash received of amount :"+amount);
    }
}
