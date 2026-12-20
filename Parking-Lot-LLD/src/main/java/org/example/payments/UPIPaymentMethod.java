package org.example.payments;

public class UPIPaymentMethod implements PaymentMethods{
    @Override
    public void pay(double amount) {
        System.out.println("Paid amount via UPI :"+amount);
    }
}
