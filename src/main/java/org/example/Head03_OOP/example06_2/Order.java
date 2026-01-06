package org.example.Head03_OOP.example06_2;

import org.example.Head03_OOP.example06_2.Payment;

public class Order {
    private Payment Payment;

    public Order(Payment payment) {
        this.Payment = payment;
    }

    public void process(double amount) {
        Payment.pay(amount);
    }

}