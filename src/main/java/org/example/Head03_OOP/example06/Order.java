package org.example.Head03_OOP.example06;

public class Order {
    private AbstractPayment abstractPayment;

    public Order(AbstractPayment payment) {
        this.abstractPayment = payment;
    }

    public void process(double amount) {
        abstractPayment.pay(amount);
    }

    public void cancel(double amount) {
        abstractPayment.cancel(amount);
    }
}