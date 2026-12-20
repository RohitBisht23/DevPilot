package org.example.payments;

public class PaymentService {
    private PaymentMethods paymentMethods;

    public PaymentService(PaymentMethods paymentMethods) {
        this.paymentMethods = paymentMethods;
    }

    public void payYouCalculatedFair(double amount) {
        paymentMethods.pay(amount);
    }
}
