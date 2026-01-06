package org.example.Head03_OOP.example06_2;

import org.example.Head03_OOP.example06_2.Payment;

public class CryptoPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("크립토로 " + amount + "원 결제 완료.");
    }
}
